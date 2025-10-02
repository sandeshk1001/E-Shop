package com.example.shop.Dto.order;


import com.example.shop.Dto.Admin.UserDetails;
import lombok.*;

import java.util.Date;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class ShowOrderDto {

    private String id;

    private List<OrderProductDto> products;

    private UserDetails customer;

    Double amount;

    private String status;

    private String date;

    private int product;

}
