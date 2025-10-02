package com.example.shop.Dao;

import com.example.shop.entity.Role;
import com.example.shop.repository.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


@Component
public class RoleDao {

    @Autowired
    RoleRepository roleRepo;
    public Role findRoleByName(String name) {
        return roleRepo.findRoleByName(name);
    }
}
