package com.example.shop.service;

import com.example.shop.Dto.Admin.UserDetails;
import com.example.shop.Dto.ResponseDto;
import com.example.shop.Dto.user.SignInResponseDto;
import com.example.shop.Dto.user.UserDto;
import com.example.shop.comman.ApiResponse;
import com.example.shop.entity.User;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public interface UserService {

    ResponseEntity<List<UserDetails>> getUserList();

    User getUserDetail(Long id);

    ResponseEntity<UserDto> getUserDetail(String token);

    ResponseDto create(UserDto user);

    public List<User> getUserListentity();

    void update(Long id,User user);

    void delete(Long id);

    SignInResponseDto signIn(UserDto userDto);

    SignInResponseDto adminSignIn(UserDto userDto);

    ResponseEntity<UserDto> getUserDetailById(String userId);

}
