package com.example.shop.controller;

import com.example.shop.Dto.ProductDto;
import com.example.shop.comman.ApiResponse;
import com.example.shop.entity.AuthenticateToken;
import com.example.shop.entity.Product;
import com.example.shop.entity.User;
import com.example.shop.entity.WishList;
import com.example.shop.exception.CustomException;
import com.example.shop.service.AuthenticateTokenService;
import com.example.shop.service.WishListService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/wishlist")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class WishListController {
    @Autowired
    WishListService service;

    @Autowired
    AuthenticateTokenService authenticateTokenService;

    @PostMapping("/add")
    public ApiResponse addToWishList(@RequestBody Product product, HttpServletRequest request){
        String token =request.getHeader("token");
        authenticateTokenService.authenticate(token);

        User user = authenticateTokenService.getUser(token);

        if(service.getUserWishList(user).stream().filter(wishList -> wishList.getProduct().getId().equals(product.getId())).collect(Collectors.toList()).size() >0){
            throw new CustomException("Product already exist");
        }

        WishList wishList = WishList.builder()
                .product(product)
                .user(user)
                .createdDate(new Date()).build();
        service.addToWishList(wishList);
        return new ApiResponse(true,"product added to wishlist");
    }

    @GetMapping("/{token}")
    public ResponseEntity<List<ProductDto>> getWishlist(HttpServletRequest request){
        String token = request.getHeader("token");

        authenticateTokenService.authenticate(token);

        List<WishList> wishlist =service.getUserWishList(authenticateTokenService.getUser(token));

        List<ProductDto> products = new ArrayList<>();
        for (WishList wishList : wishlist) {
            products.add(new ProductDto(wishList.getProduct()));
        }
        return new ResponseEntity<>(products, HttpStatus.OK);

    }
}
