package com.example.shop.repository;

import com.example.shop.entity.AuthenticateToken;
import com.example.shop.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuthenticateTokenRepository extends JpaRepository<AuthenticateToken,Long> {

    AuthenticateToken findByUser(User user);

    AuthenticateToken findByToken(String token);

    boolean existsByToken(String token);
}
