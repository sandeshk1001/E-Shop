package com.example.shop.Dto;

import com.example.shop.entity.Category;
import com.example.shop.entity.Product;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import javax.persistence.*;
import java.io.File;
import java.math.BigDecimal;
import java.util.Date;

@Data
@NoArgsConstructor
@Builder
@AllArgsConstructor
@ToString
public class ProductDto {

    private Long id;
    private String sku;
    private String name;
    private String description;
    private BigDecimal unitPrice;
    private String imageUrl;
    private boolean active;
    private int unitsInStock;
    private Date dataCreated;
    private Date lastUpdate;
    private Category category;
    public ProductDto(Product product){
        id=product.getId();
        sku = product.getSku();
        name= product.getName();
        description=product.getDescription();
        unitPrice= product.getUnitPrice();
        imageUrl= product.getImageUrl();
        active= product.isActive();
        unitPrice=product.getUnitPrice();
        dataCreated=product.getDataCreated();
        lastUpdate=product.getLastUpdate();
        category= product.getCategory();
    }

}

