package com.example.shop.controller;

import com.example.shop.Dto.cart.AddToCartDto;
import com.example.shop.Dto.cart.CartDto;
import com.example.shop.Dto.cart.CartItemDto;
import com.example.shop.comman.ApiResponse;
import com.example.shop.service.AuthenticateTokenService;
import com.example.shop.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

@RestController
@RequestMapping("/cart")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class CartController {

    @Autowired
    CartService cartService;

    @Autowired
    AuthenticateTokenService authenticateTokenService;

    @PostMapping("/add")
    ResponseEntity<ApiResponse> addToCart(@RequestBody AddToCartDto cartDto, HttpServletRequest request){
        return cartService.addToCart(cartDto, request.getHeader("token"));
    }

    @GetMapping("/get")
    ResponseEntity<CartDto> getCart(HttpServletRequest request){
        System.out.println(request.toString());
        String token = request.getHeader("token");
        System.out.println(token);
        return cartService.getcartItem(token);
    }

    @DeleteMapping("/delete/{id}")
    ResponseEntity<ApiResponse> deleteCartItem(@PathVariable("id") String cartItemId,HttpServletRequest request){
        return cartService.deleteCartItem(Long.valueOf(cartItemId),request.getHeader("token"));
    }

    @DeleteMapping("/deleteAll")
    ResponseEntity<ApiResponse> deleteCart(@RequestBody List<CartItemDto> cartItemDtoList, HttpServletRequest request){
//        return cartService.deleteCart(cartDto,request.getHeader("token"));
        System.out.println(cartItemDtoList);
        return cartService.deleteCart(cartItemDtoList,request.getHeader("token"));
    }

    @PutMapping("/update")
    ResponseEntity<ApiResponse> updateCartItem(@RequestBody CartItemDto cartItemDto,HttpServletRequest request){
        return cartService.updateCartItem(cartItemDto, request.getHeader("token"));
    }
}

