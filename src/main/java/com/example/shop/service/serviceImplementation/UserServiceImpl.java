package com.example.shop.service.serviceImplementation;

import com.example.shop.Dto.Admin.UserDetails;
import com.example.shop.Dto.ResponseDto;
import com.example.shop.Dto.user.SignInResponseDto;
import com.example.shop.Dto.user.UserDto;
import com.example.shop.entity.AuthenticateToken;
import com.example.shop.entity.Role;
import com.example.shop.entity.User;
import com.example.shop.exception.AuthenticationFailedException;
import com.example.shop.exception.CustomException;
import com.example.shop.repository.RoleRepository;
import com.example.shop.repository.UserRepository;
import com.example.shop.service.AuthenticateTokenService;
import com.example.shop.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import javax.xml.bind.DatatypeConverter;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    UserRepository repository;

    @Autowired
    RoleRepository roleRepository;

    @Autowired
    AuthenticateTokenService authenticateTokenService;

    public UserServiceImpl(UserRepository repository, RoleRepository roleRepository,AuthenticateTokenService authenticateTokenService) {
        this.repository = repository;
        this.roleRepository=roleRepository;
        this.authenticateTokenService = authenticateTokenService;
    }

    @Override
    public ResponseEntity<List<UserDetails>> getUserList() {
        List<UserDetails> userDtoList = new ArrayList<>();
        List<User> userList=repository.findAll();
        System.out.println(userList);
        for(User user : userList){
            UserDetails userDetails =new UserDetails(user);
            userDetails.setRole("USER");
            System.out.println("userDto :"+userDetails);
            userDtoList.add(userDetails);
        }
        System.out.println(userDtoList);
        return new ResponseEntity<>(userDtoList,HttpStatus.OK);
    }

    @Override
    public List<User> getUserListentity() {
        List<UserDetails> userDtoList = new ArrayList<>();
        List<User> userList=repository.findAll();
        System.out.println(userList);
        for(User user : userList){
            UserDetails userDetails =new UserDetails(user);
            userDetails.setRole("USER");
            System.out.println("userDto :"+userDetails);
            userDtoList.add(userDetails);
        }
        System.out.println(userList);
        return userList;
    }

    @Override
    public User getUserDetail(Long id) {
        return repository.getById(id);
    }

    @Override
    public ResponseEntity<UserDto> getUserDetail(String token) {
        System.out.println("token :"+token);
        authenticateTokenService.authenticate(token);
        UserDto userDto = new UserDto(authenticateTokenService.getUser(token));
        return new ResponseEntity<>(userDto, HttpStatus.OK);
    }


    @Override
    public ResponseEntity<UserDto> getUserDetailById(String id) {
        Optional<User> userOptional = repository.findById(Long.parseLong(id));
        UserDto userDto = new UserDto(userOptional.get());
        return new ResponseEntity<>(userDto, HttpStatus.OK);
    }

    @Override
    public ResponseDto create(UserDto userDto) {
        User user;
        if(Objects.nonNull(repository.findByEmail(userDto.getEmail())))
            throw new CustomException("User already exist");
//        if(!Objects.nonNull(roleRepository.findRoleByName(userDto.getRole())))
//            throw new CustomException("Role not exist");
        try {
            Role role = roleRepository.findRoleByName(userDto.getRole());
            Set<Role> roleSet = new HashSet<>();
            roleSet.add(role);
            String encryptedpassword = hashPassword(userDto.getPassword());
            System.out.println(encryptedpassword);
            userDto.setPassword(encryptedpassword);
            user=getUser(userDto);
            user.setRoles(roleSet);
            System.out.println(user);
        }catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            throw new CustomException(e.getMessage());
        }
        repository.save(user);
        final AuthenticateToken token =new AuthenticateToken(user);
        authenticateTokenService.saveConfirmationToken(token);
        return new ResponseDto("success","Registered");
    }

    @Override
    public void update(Long id, User user) {
        repository.save(user);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    @Override
    public SignInResponseDto signIn(UserDto userDto) {
        if(Objects.isNull(repository.findByEmail(userDto.getEmail())))
            throw new AuthenticationFailedException("No User found");

        User user = repository.findByEmail(userDto.getEmail());
        if(user.getRoles().stream().filter(role -> role.getName().equals("USER")).collect(Collectors.toList()).isEmpty()){
            throw new CustomException("User is not a user");
        }
        try {
            String password=hashPassword(userDto.getPassword());
            System.out.println(user.getPassword()+"/n"+password);
            if(!user.getPassword().equals(password)){
                throw new AuthenticationFailedException("Password is wrong ");
            }
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            throw new AuthenticationFailedException(e.getMessage());
        }
        AuthenticateToken token = authenticateTokenService.getToken(user);
        if (Objects.isNull(token)){
            throw new CustomException("Toke not found");
        }
        return new SignInResponseDto("Success",token.getToken(),new UserDto(user));
    }

    @Override
    public SignInResponseDto adminSignIn(UserDto userDto) {
        if(Objects.isNull(repository.findByEmail(userDto.getEmail())))
            throw new AuthenticationFailedException("No User found");

        User user = repository.findByEmail(userDto.getEmail());

        if(user.getRoles().stream().filter(role -> role.getName().equals("ADMIN")).collect(Collectors.toList()).isEmpty()){
            throw new CustomException("User is not admin");
        }
        try {
            String password=hashPassword(userDto.getPassword());
            System.out.println(user.getPassword()+"/n"+password);
            if(!user.getPassword().equals(password)){
                throw new AuthenticationFailedException("Password is wrong ");
            }
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            throw new AuthenticationFailedException(e.getMessage());
        }
        AuthenticateToken token = authenticateTokenService.getToken(user);
        if (Objects.isNull(token)){
            throw new CustomException("Toke not found");
        }
        if(!userDto.getRole().equals("ADMIN")){
            throw new CustomException("not Admin");
        }
        UserDto userDto1 = new UserDto(user);
        System.out.println(userDto1);
        return new SignInResponseDto("Success Admin",token.getToken(),userDto1);
    }

    String hashPassword(String password) throws NoSuchAlgorithmException {
        MessageDigest md = MessageDigest.getInstance("MD5");
        md.update(password.getBytes());
        byte[] digest = md.digest();
        String myHash = DatatypeConverter
                .printHexBinary(digest).toUpperCase();
        return myHash;
    }



    private User getUser(UserDto userDto){
        return User.builder()
                .email(userDto.getEmail())
                .password(userDto.getPassword())
                .firstName(userDto.getFirstName())
                .lastName(userDto.getLastName())
                .mob(userDto.getMob()).build();
    }

    private UserDto getUserDto(User user){
        return UserDto.builder()
                .email(user.getEmail())
                .password(user.getPassword())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .mob(user.getMob()).build();
    }
}