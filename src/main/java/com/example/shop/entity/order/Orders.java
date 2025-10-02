package com.example.shop.entity.order;

import com.example.shop.entity.User;
import lombok.*;

import javax.persistence.*;
import java.util.Date;
import java.util.UUID;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
@Table(name = "orders")
public class Orders {
    @Id
    String orderId;

    Double totalAmount;

    @ManyToOne(targetEntity = User.class,fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id")
    private User user;

    @Column(name = "created_date")
    private Date createdDate;

    @Column(name = "payment_status")
    private String status;

    public Orders(User user,String status,Double totalAmmount){
        this.user=user;
        this.orderId = "#"+ UUID.randomUUID().toString().replaceAll("-", "").toUpperCase();
        this.status=status;
        this.createdDate=new Date();
        this.totalAmount=totalAmmount;
    }
}
