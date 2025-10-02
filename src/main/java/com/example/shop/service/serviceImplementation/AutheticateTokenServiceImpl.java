package com.example.shop.service.serviceImplementation;

import com.example.shop.entity.AuthenticateToken;
import com.example.shop.entity.User;
import com.example.shop.exception.AuthenticationFailedException;
import com.example.shop.repository.AuthenticateTokenRepository;
import com.example.shop.service.AuthenticateTokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.Optional;

@Service
public class AutheticateTokenServiceImpl implements AuthenticateTokenService {

    @Autowired
    AuthenticateTokenRepository repository;

    @Override
    public void saveConfirmationToken(AuthenticateToken token) {
        repository.save(token);
    }

    @Override
    public AuthenticateToken getToken(User user) {
        return (!repository.findByUser(user).equals(null)) ? repository.findByUser(user) :null;
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    public User getUser(String token){
        if(!repository.existsByToken(token)){
            throw new AuthenticationFailedException("Token is not valid");
        }
        Optional<User> optionalUser= Optional.ofNullable(repository.findByToken(token).getUser());
        return optionalUser.get();
    }
    @Override
    public void authenticate(String token) {
        if(Objects.isNull(token) || token.isEmpty() || token.equals(" ")){
            throw new AuthenticationFailedException("Token is not present");
        }else {
            Optional<User> optionalUser = Optional.ofNullable(getUser(token));
            if (optionalUser.isEmpty()) {
                throw new AuthenticationFailedException("Token is not valid");
            }
        }
    }
}
