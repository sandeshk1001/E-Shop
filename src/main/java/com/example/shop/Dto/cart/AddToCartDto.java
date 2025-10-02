package com.example.shop.Dto.cart;

import com.example.shop.entity.Product;
import com.example.shop.entity.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AddToCartDto {

    private int id;
    private @NotNull int quantity;
    private User user;
    private @NotNull Product product;

}
