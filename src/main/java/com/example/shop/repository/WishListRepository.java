package com.example.shop.repository;

import com.example.shop.entity.User;
import com.example.shop.entity.WishList;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WishListRepository extends JpaRepository<WishList,Long> {


    List<WishList> findByUser(User user);

    List<WishList> findByUserOrderByCreatedDateDesc(User user);

}
