package com.example.shop.serviceImpl;

import com.example.shop.Dto.ResponseDto;
import com.example.shop.Dto.user.UserDto;
import com.example.shop.entity.Role;
import com.example.shop.entity.User;
import com.example.shop.repository.RoleRepository;
import com.example.shop.repository.UserRepository;
import com.example.shop.service.AuthenticateTokenService;
import com.example.shop.service.UserService;
import com.example.shop.service.serviceImplementation.AutheticateTokenServiceImpl;
import com.example.shop.service.serviceImplementation.UserServiceImpl;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.HashSet;
import java.util.Set;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@SpringBootTest
class UserServiceImplTest {

    @Mock
    private UserRepository userRepository;
    @InjectMocks
    private UserServiceImpl userService;
    private AutoCloseable autoCloseable;
    @Mock
    private RoleRepository roleRepository;

    @InjectMocks
    private AutheticateTokenServiceImpl authenticateTokenService;

    private User user;
//    private UserDto userDto;

    @BeforeEach
    void setUp() {
        autoCloseable= MockitoAnnotations.openMocks(this);
        userService = new UserServiceImpl(userRepository,roleRepository,authenticateTokenService);
        Set<Role> rolesSet= new HashSet<>();
        rolesSet.add(new Role(2L,"ADMIN",""));
        user = new User();
        user.setId(1L);
        user.setEmail("test@gmail.com");
        user.setFirstName("test");
        user.setLastName("1");
        user.setPassword("test");
        user.setMob("1234567890");
    }

    @Test
    void getUserList() {}

    @Test
    void testcreate() {
        UserDto userDto =new ModelMapper().map(user,UserDto.class);
        userDto.setRole("ADMIN");
        Assertions.assertThat(userService.create(userDto)).isEqualTo("success");
    }

    @AfterEach
    void tearDown() throws Exception {
        autoCloseable.close();
    }
//
//
//

//
//    @Test
//    void testGetUserDetail() {
//    }
//
//    @Test
//    void getUserDetailById() {
//    }


//
//    @Test
//    void update() {
//    }
//
//    @Test
//    void delete() {
//    }

//
//    @Test
//    void signIn() {
//    }
//
//    @Test
//    void adminSignIn() {
//    }
//
//    @Test
//    void hashPassword() {
//    }
}