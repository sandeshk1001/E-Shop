package com.example.shop.repository;

import com.example.shop.entity.User;
import com.example.shop.entity.order.Orders;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrdersRepository extends JpaRepository<Orders,String> {

    List<Orders> findAllByUser(User user);

    List<Orders> findAllByOrderId(Orders orders);

}
