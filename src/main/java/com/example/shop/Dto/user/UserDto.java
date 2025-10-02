package com.example.shop.Dto.user;

import com.example.shop.entity.Role;
import com.example.shop.entity.User;
import lombok.*;

import java.util.Set;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class UserDto {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String mob;
    private String password;
    private String role;

    public UserDto(User user){
        id= user.getId();
        firstName= user.getFirstName();
        lastName= user.getLastName();
        email= user.getEmail();
        mob= user.getMob();
        for(Role roles : user.getRoles()){
            role=roles.getName();
        }
    }
}
