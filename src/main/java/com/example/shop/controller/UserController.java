package com.example.shop.controller;

import com.example.shop.Dto.Admin.UserDetails;
import com.example.shop.Dto.ResponseDto;
import com.example.shop.Dto.user.SignInResponseDto;
import com.example.shop.Dto.user.UserDto;
import com.example.shop.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

@RestController
@RequestMapping("/user")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class UserController {

    @Autowired
    UserService service;

    @PostMapping("/create")
    public ResponseDto create(@RequestBody UserDto userDto){
        System.out.println(userDto);
        return service.create(userDto);
    }

    @PostMapping("/hello")
    public String getMessage(){
        return "hello";
    }

    @PostMapping("/login")
    public SignInResponseDto login(@RequestBody UserDto userDto){
        return service.signIn(userDto);
    }

    @GetMapping("/getDetails")
    public ResponseEntity<UserDto> getUser(HttpServletRequest request){
        System.out.println(request.getHeader("token"));
        return service.getUserDetail(request.getHeader("token"));
    }

    @GetMapping("/getDetailsById/{userId}")
    public ResponseEntity<UserDto> getUserById(@PathVariable String userId){
        return service.getUserDetailById(userId);
    }

    @GetMapping("/getUsers")
    public ResponseEntity<List<UserDetails>> getUserList(){
        return service.getUserList();
    }
}
