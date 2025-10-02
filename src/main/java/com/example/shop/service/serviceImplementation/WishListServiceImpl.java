package com.example.shop.service.serviceImplementation;

import com.example.shop.entity.User;
import com.example.shop.entity.WishList;
import com.example.shop.repository.WishListRepository;
import com.example.shop.service.WishListService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WishListServiceImpl implements WishListService {

    @Autowired
    WishListRepository repository;

    @Override
    public void addToWishList(WishList wishList) {
        repository.save(wishList);
    }

    @Override
    public List<WishList> getUserWishList(User user) {
        return repository.findByUserOrderByCreatedDateDesc(user);
    }

    @Override
    public List<WishList> getUserWishList(String token) {
        return null;
    }

}
