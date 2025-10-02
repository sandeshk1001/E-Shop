package com.example.shop.entity.order;

import com.example.shop.Dto.order.OrderProductDto;
import com.example.shop.entity.Product;
import com.example.shop.entity.User;
import lombok.*;
import javax.persistence.*;
import java.math.BigDecimal;
import java.util.Date;


@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
@Table(name = "product_order")
public class OrderProductDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @ManyToOne(targetEntity = Orders.class,fetch = FetchType.EAGER)
    @JoinColumn(name = "order_id")
    private Orders orders;

    @ManyToOne(targetEntity = Product.class,fetch = FetchType.EAGER)
    @JoinColumn(name = "product_id")
    private Product product;

    private BigDecimal amount;

    private int quantity;

    public OrderProductDetail(OrderProductDto orderProductDto) {
        product=orderProductDto.getProduct();
        amount= orderProductDto.getAmount();
        quantity = orderProductDto.getQuantity();
    }

//
//    public Order(User user,String productId,String status){
//        this.user=user;
//        this.orderId = "#"+UUID.randomUUID().toString().replaceAll("-", "").toUpperCase();
//        this.productId=productId;
//        this.status=status;
//        this.createdDate=new Date();
//    }

}
