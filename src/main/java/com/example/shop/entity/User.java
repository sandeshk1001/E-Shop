package com.example.shop.entity;

import com.example.shop.Dto.user.UserDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.Set;

@Entity
@Table(name = "users")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Long id;
    @Column(name = "first_name")
    private String firstName;
    @Column(name = "last_name")
    private String lastName;
    private String email;
    private String mob;
    private String password;

    @ManyToMany(fetch= FetchType.EAGER, cascade= CascadeType.PERSIST)
    @JoinTable(name="USER_ROLE",
            joinColumns = {
                    @JoinColumn(name="USER_ID")
            },
            inverseJoinColumns = {
                    @JoinColumn(name="ROLE_ID")
            }
    )
    private Set<Role> roles;

    public User(UserDto user){
        firstName= user.getFirstName();
        lastName= user.getLastName();
        email= user.getEmail();
        mob= user.getMob();
    }
}