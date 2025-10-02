package com.example.shop.Dao;

import com.example.shop.Dto.Admin.OrderList;
import com.example.shop.Dto.Admin.UserDetails;
import com.example.shop.Dto.order.OrderProductDto;
import com.example.shop.Dto.order.ShowOrderDto;
import com.example.shop.entity.User;
import com.example.shop.entity.order.OrderProductDetail;
import com.example.shop.entity.order.Orders;
import com.example.shop.repository.OrderProductDetailRepository;
import com.example.shop.repository.OrdersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

@Component
public class OrderDao {

    @Autowired
    OrdersRepository orderRepository;

    @Autowired
    OrderProductDetailRepository orderProductDetailRepository;

    public List<ShowOrderDto>  getOrderListById(Long userId){
        User user = new User();
        user.setId(userId);
        List<ShowOrderDto> orderDtoList = new ArrayList<>();
        List<Orders> orderList=orderRepository.findAllByUser(user);
        for(Orders orders : orderList){
            List<OrderProductDto> orderProductDtoList = new ArrayList<>();
            for (OrderProductDetail orderProductDetail : orderProductDetailRepository.findAllByOrders(orders)){
                orderProductDtoList.add(new OrderProductDto(orderProductDetail));
            }

            SimpleDateFormat DateFor = new SimpleDateFormat("dd/MM/yyyy");
            String stringDate= DateFor.format(orders.getCreatedDate());

            orderDtoList.add(new ShowOrderDto(orders.getOrderId(),
                    orderProductDtoList,
                    new UserDetails(orders.getUser()),
                    orders.getTotalAmount(),
                    orders.getStatus(),
                    stringDate,
                    orderProductDtoList.size()
            ));
        }
        return orderDtoList;
    }

    public OrderList getOrderList(){
        Double totalPrice=0.0;
        List<ShowOrderDto> orderDtoList = new ArrayList<>();
        List<Orders> orderList=orderRepository.findAll();
        for(Orders orders : orderList) {
            List<OrderProductDto> orderProductDtoList = new ArrayList<>();
            for (OrderProductDetail orderProductDetail : orderProductDetailRepository.findAllByOrders(orders)) {
                orderProductDtoList.add(new OrderProductDto(orderProductDetail));
            }
            SimpleDateFormat DateFor = new SimpleDateFormat("dd/MM/yyyy");
            String stringDate= DateFor.format(orders.getCreatedDate());
            orderDtoList.add(new ShowOrderDto(orders.getOrderId(),
                    orderProductDtoList,
                    new UserDetails(orders.getUser()),
                    orders.getTotalAmount(),
                    orders.getStatus(),
                    stringDate,
                    orderProductDtoList.size()
            ));
            totalPrice +=orders.getTotalAmount();
        }
        System.out.println(orderDtoList);
        OrderList orderList1 = new OrderList(orderDtoList,totalPrice);
        return orderList1;
    }
}