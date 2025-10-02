package com.example.shop.service;

import com.example.shop.Dto.cart.AddToCartDto;
import com.example.shop.Dto.cart.CartDto;
import com.example.shop.Dto.cart.CartItemDto;
import com.example.shop.comman.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface CartService {
    ResponseEntity<ApiResponse> addToCart(AddToCartDto cartDto, String token);

    ResponseEntity<CartDto> getcartItem(String token);

    ResponseEntity<ApiResponse> deleteCartItem(Long cartId, String token);

    ResponseEntity<ApiResponse> updateCartItem(CartItemDto cartItemDto, String token);

    ResponseEntity<ApiResponse> deleteCart(List<CartItemDto> cartItemDtoList, String token);
}
