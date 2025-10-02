package com.example.shop.repo;

import com.example.shop.entity.User;
import com.example.shop.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.HashSet;

import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    private User user;
    @BeforeEach
    void setUp() {
        user = User.builder()
                .id(6L)
                .firstName("Test")
                .lastName("Last")
                .password("12345")
                .email("test@gmail.com")
                .mob("1234567890")
                .roles(new HashSet<>()).build();
    }

//    @Test
//    void saveUser(){
//        User result = userRepository.save(user);
//        assertEquals(user.getFirstName(),result.getFirstName());
//    }

    @Test
    void findByEmail() {
        User result = userRepository.findByEmail(user.getEmail());
        assertEquals(user.getFirstName(),result.getFirstName());
    }

    @Test
    void isUserExistByID() {
        assertTrue(userRepository.isUserExistByID(6L));
    }

}