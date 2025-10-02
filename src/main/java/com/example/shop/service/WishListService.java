package com.example.shop.service;

import com.example.shop.entity.User;
import com.example.shop.entity.WishList;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Service
public interface WishListService {

    void addToWishList(WishList wishList);

    List<WishList> getUserWishList(User user);

    List<WishList>getUserWishList(String token);
}
