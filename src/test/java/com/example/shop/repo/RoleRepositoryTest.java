package com.example.shop.repo;

import com.example.shop.entity.Role;
import com.example.shop.repository.RoleRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.core.AutoConfigureCache;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class RoleRepositoryTest {

    @Autowired
    private RoleRepository roleRepository;
    private Role role;

    @BeforeEach
    void setUp() {
        role = Role.builder().id(1L).name("USER").build();
    }

    @AfterEach
    void tearDown() {
    }

    @Test
    void findRoleByName() {
        Role result= roleRepository.findRoleByName(role.getName());
        assertEquals(role.getName(),result.getName());
    }
}