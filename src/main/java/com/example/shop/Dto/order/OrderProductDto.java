package com.example.shop.Dto.order;

import com.example.shop.entity.Product;
import com.example.shop.entity.order.OrderProductDetail;
import lombok.*;

import java.math.BigDecimal;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class OrderProductDto {

    private Product product;

    private int quantity;

    private BigDecimal amount;

    public OrderProductDto(OrderProductDetail orderProductDetail){
        product= orderProductDetail.getProduct();
        quantity =orderProductDetail.getQuantity();
        amount= orderProductDetail.getAmount();
    }

}
