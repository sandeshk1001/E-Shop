package com.example.shop.service;

import com.example.shop.Dto.checkout.CheckoutItemDto;
import com.example.shop.Dto.checkout.StripeResponse;
import com.example.shop.Dto.order.OrderDto;
import com.example.shop.Dto.order.ShowOrderDto;
import com.example.shop.Dto.user.UserDto;
import com.example.shop.comman.ApiResponse;
import com.stripe.exception.StripeException;
import com.stripe.model.checkout.Session;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface OrderService {

    //------------- for checkout stripe session ------------------------------
    Session createSession(List<CheckoutItemDto> checkoutItemDtoList) throws StripeException;

    ResponseEntity<StripeResponse> stripeResponse(List<CheckoutItemDto> checkoutItemDtoList);

    ResponseEntity<ApiResponse> getSessionDetail(String id) throws StripeException;

    //-------------main order save after payment -----------------------------
    ResponseEntity<ApiResponse> saveOrder(OrderDto orderDto,String token);
    //------------ order list by user ---------------------------
    ResponseEntity<List<ShowOrderDto>> getOrderList(String token);

    public ResponseEntity<List<ShowOrderDto>> getOrderListById(Long id);

    ResponseEntity<?> getOrderGraph(Long userid);

    ResponseEntity<?> getOrderList();
}
