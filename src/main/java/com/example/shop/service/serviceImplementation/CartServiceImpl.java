package com.example.shop.service.serviceImplementation;

import com.example.shop.Dto.cart.AddToCartDto;
import com.example.shop.Dto.cart.CartDto;
import com.example.shop.Dto.cart.CartItemDto;
import com.example.shop.Dto.user.UserDto;
import com.example.shop.comman.ApiResponse;
import com.example.shop.entity.Cart;
import com.example.shop.entity.Product;
import com.example.shop.entity.User;
import com.example.shop.exception.AuthenticationFailedException;
import com.example.shop.exception.CustomException;
import com.example.shop.exception.ProductNotExistsException;
import com.example.shop.repository.CartRepository;
import com.example.shop.service.AuthenticateTokenService;
import com.example.shop.service.CartService;
import com.example.shop.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CartServiceImpl implements CartService {

    @Autowired
    CartRepository cartRepository;

    @Autowired
    AuthenticateTokenService authenticateTokenService;

    @Autowired
    ProductService productService;

    List<Cart> getCartList(User user){
        return cartRepository.findByUser(user);
    }

    @Override
    public ResponseEntity<ApiResponse> addToCart(AddToCartDto cartDto , String token){
        authenticateTokenService.authenticate(token);
        User user=authenticateTokenService.getUser(token);
        Product product=new Product(productService.getProductDetail(cartDto.getProduct().getId()));
        if(Objects.isNull(user))
            throw new AuthenticationFailedException("Token is not valid");
        if(Objects.isNull(product))
            throw new ProductNotExistsException("product not found");
        cartDto.setProduct(product);
        cartDto.setUser(user);
        List<Cart> listCart = getCartList(user).stream().filter(cart -> cart.getProduct().getId().equals(cartDto.getProduct().getId())).collect(Collectors.toList());
        if (!listCart.isEmpty()) {
            Cart cart =listCart.get(0);
            int q =cart.getQuantity();
            q++;
            cart.setQuantity(q);
            cartRepository.save(cart);
            return new ResponseEntity<>(new ApiResponse(true, "Item has been added in cart"), HttpStatus.OK);
        }
        cartRepository.save(getCart(cartDto));
        return new ResponseEntity<>(new ApiResponse(true,"Item has been added in cart"), HttpStatus.OK);
    }

    @Override
    public ResponseEntity<CartDto> getcartItem(String token) {
        authenticateTokenService.authenticate(token);
        List<CartItemDto> cartItems = new ArrayList<>();
        User user = authenticateTokenService.getUser(token);
        UserDto userDto = new UserDto(user);
        List<Cart> cartList=getCartList(user);
        cartList.forEach(cart -> cartItems.add(new CartItemDto(cart)));
        Double totalPrice=0.0;
        for (CartItemDto cartItemDto:cartItems)
            totalPrice += cartItemDto.getQuantity()*cartItemDto.getProduct().getUnitPrice().doubleValue();
        return new ResponseEntity(new CartDto(cartItems,totalPrice,userDto),HttpStatus.OK);
    }

    @Override
    public ResponseEntity<ApiResponse> deleteCartItem(Long cartId, String token) {
        authenticateTokenService.authenticate(token);
        User user = authenticateTokenService.getUser(token);
        Optional<Cart> cartOptional = cartRepository.findById(cartId);
        if(cartOptional.isEmpty()){
            throw new CustomException("cart item invalid");
        }
        Cart cart = cartOptional.get();
        cartRepository.delete(cart);
        return new ResponseEntity<>(new ApiResponse(true,"Item has been removed "),HttpStatus.OK);
    }

    @Override
    public ResponseEntity<ApiResponse> updateCartItem(CartItemDto cartItemDto, String token) {
        authenticateTokenService.authenticate(token);
        User user = authenticateTokenService.getUser(token);
        Optional<Cart> cartOptional = cartRepository.findById(cartItemDto.getId());
        if(cartOptional.isEmpty())
            return new ResponseEntity<>(new ApiResponse(false,"Cart not found"),HttpStatus.NOT_FOUND);
        Cart existingCart = cartOptional.get();
        if(!existingCart.getUser().getId().equals(user.getId()))
            return new ResponseEntity<>(new ApiResponse(false,"user Envalid"),HttpStatus.NOT_FOUND);
        existingCart.setQuantity(cartItemDto.getQuantity());
        cartRepository.save(existingCart);
        return new ResponseEntity<>(new ApiResponse(true,"Updated "),HttpStatus.OK);
    }

    @Override
    public ResponseEntity<ApiResponse> deleteCart( List<CartItemDto> cartItemDtoList, String token) {
        List<Cart> cartList= new ArrayList<>();
        cartItemDtoList.forEach(cartItemDto -> cartList.add(new Cart(cartItemDto)));
        cartRepository.deleteAll(cartList);
        return new ResponseEntity<>(new ApiResponse(true,"deleted"),HttpStatus.OK);
    }

    Cart getCart(AddToCartDto cartDto){
        return Cart.builder()
                .user(cartDto.getUser())
                .product(cartDto.getProduct())
                .quantity(cartDto.getQuantity()).build();
    }

}
