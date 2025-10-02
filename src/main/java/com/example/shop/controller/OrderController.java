package com.example.shop.controller;

import com.example.shop.Dto.checkout.CheckoutItemDto;
import com.example.shop.Dto.checkout.StripeResponse;
import com.example.shop.Dto.order.OrderDto;
import com.example.shop.Dto.order.ShowOrderDto;
import com.example.shop.comman.ApiResponse;
import com.example.shop.service.AuthenticateTokenService;
import com.example.shop.service.OrderService;
import com.stripe.exception.StripeException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpServletRequest;
import java.util.List;

@RestController
@RequestMapping("/order")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class OrderController {

    @Autowired
    AuthenticateTokenService authenticateTokenService;

    @Autowired
    OrderService orderService;

    @PostMapping("/create-checkout-session")
    public ResponseEntity<StripeResponse> checkoutList(@RequestBody List<CheckoutItemDto> checkoutItemDtoList) throws StripeException {
        System.out.println("Data :"+checkoutItemDtoList);
        return orderService.stripeResponse(checkoutItemDtoList);
    }

    @GetMapping("/get/{id}")
    public  ResponseEntity<ApiResponse> get(@PathVariable String id) throws StripeException {
        return orderService.getSessionDetail(id);
    }

    @PostMapping("/create")
    public ResponseEntity<ApiResponse> saveOrder(@RequestBody OrderDto orderDto, HttpServletRequest request){
        return orderService.saveOrder(orderDto,request.getHeader("token"));
    }

    @GetMapping("/getOrderList")
    public ResponseEntity<List<ShowOrderDto>> getOrderList(HttpServletRequest request){
        return orderService.getOrderList(request.getHeader("token"));
    }

}
