package com.example.shop.Dto.cart;

import com.example.shop.entity.Cart;
import com.example.shop.entity.Product;
import com.example.shop.entity.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CartItemDto {
    private Long id;
    private int quantity;
    private Product product;

    public CartItemDto(Cart cart) {
        id =cart.getId();
        quantity= cart.getQuantity();
        product=cart.getProduct();
    }
}
