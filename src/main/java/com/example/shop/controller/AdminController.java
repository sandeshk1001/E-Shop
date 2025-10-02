package com.example.shop.controller;

import com.example.shop.Dto.ProductDto;
import com.example.shop.Dto.user.SignInResponseDto;
import com.example.shop.Dto.user.UserDto;
import com.example.shop.entity.User;
import com.example.shop.service.OrderService;
import com.example.shop.service.ProductService;
import com.example.shop.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/admin")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class AdminController {

    @Autowired
    private UserService userService;

    @Autowired
    private ProductService productService;

    @Autowired
    private OrderService orderService;

    @PostMapping("/login")
    public SignInResponseDto adminLogin(@RequestBody UserDto userDto){
        return userService.adminSignIn(userDto);
    }

    @GetMapping("/getUserList")
    private List<User> getUserList(){
        return userService.getUserListentity();
    }
    @GetMapping("/getUserOrder/{userid}")
    private ResponseEntity<?> getUserOrders(@PathVariable String userid){
        return orderService.getOrderListById(Long.parseLong(userid));
    }

    @GetMapping("/getUserTransactionGraph/{userid}")
    private ResponseEntity<?> getUserTransactionGraph(@PathVariable String userid){
        return orderService.getOrderGraph(Long.parseLong(userid));
    }

    @GetMapping("/getProductList")
    private ResponseEntity<?> getProductsList(){
        return new ResponseEntity<List<ProductDto>>(productService.getProductList(), HttpStatus.OK);
    }

    @PostMapping("/create/product")
    private ResponseEntity<?> addProduct(@RequestBody ProductDto pr){
        productService.create(pr);
        return new ResponseEntity<String>(pr.toString(),HttpStatus.OK);
    }

    @GetMapping("/getOrderList")
    private ResponseEntity<?> getOrderList(){
        return orderService.getOrderList();
    }
}
