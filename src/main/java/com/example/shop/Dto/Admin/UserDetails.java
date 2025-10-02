package com.example.shop.Dto.Admin;

import com.example.shop.entity.User;
import lombok.Data;

@Data
public class UserDetails {

    private Long id;
    private String username;
    private String email;
    private String mob;
    private String role;

    public UserDetails(User user){
        id= user.getId();
        username= user.getFirstName()+" "+user.getLastName();
        email= user.getEmail();
        mob= user.getMob();
    }
}
