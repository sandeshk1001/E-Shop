package com.example.shop.Dto.order;

import lombok.*;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class OrderDto {

    private List<OrderProductDto> products;

    private String status;

    private Double totalAmount;

}

