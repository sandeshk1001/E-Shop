package com.example.shop.Dto.cart;

import com.example.shop.Dto.user.UserDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CartDto {
    private List<CartItemDto> products;
    private Double totalPrice;
    private UserDto user;
}
