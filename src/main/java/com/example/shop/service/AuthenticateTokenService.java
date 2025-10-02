package com.example.shop.service;

import com.example.shop.entity.AuthenticateToken;
import com.example.shop.entity.User;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public interface AuthenticateTokenService {

    AuthenticateToken getToken(User user);

    void delete(Long id);

    User getUser(String token);

    void saveConfirmationToken(AuthenticateToken token);

    void authenticate(String token);
}
