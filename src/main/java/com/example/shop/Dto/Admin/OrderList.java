package com.example.shop.Dto.Admin;

import com.example.shop.Dto.order.ShowOrderDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderList {

    List<ShowOrderDto> orders;

    Double totalPrice;
}
