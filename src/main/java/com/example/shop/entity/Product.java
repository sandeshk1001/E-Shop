package com.example.shop.entity;

import com.example.shop.Dto.ProductDto;
import lombok.*;
import net.minidev.json.annotate.JsonIgnore;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import javax.persistence.*;
import java.math.BigDecimal;
import java.util.Date;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
@Table(name = "product")
public class Product {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "sku")
    private String sku;
    @Column(name = "name")
    private String name;
    @Column(name = "description")
    private String description;
    @Column(name = "unit_price")
    private BigDecimal unitPrice;
    @Column(name = "image_url")
    private String imageUrl;
    @Column(name = "active")
    private boolean active;
    @Column(name = "units_in_stock")
    private int unitsInStock;
    @Column(name = "date_created")
    @CreationTimestamp
    private Date dataCreated;
    @Column(name = "last_updated")
    @UpdateTimestamp
    private Date lastUpdate;

    @ManyToOne
    @JsonIgnore
    @JoinColumn(
            name = "category_id",
            nullable = false
    )
    private Category category;

    public Product(ProductDto productDetail) {
        id=productDetail.getId();
        sku = productDetail.getSku();
        name= productDetail.getName();
        description=productDetail.getDescription();
        unitPrice= productDetail.getUnitPrice();
        imageUrl= productDetail.getImageUrl();
        active= productDetail.isActive();
        unitPrice=productDetail.getUnitPrice();
        dataCreated=productDetail.getDataCreated();
        lastUpdate=productDetail.getLastUpdate();
        category= productDetail.getCategory();

    }
}
