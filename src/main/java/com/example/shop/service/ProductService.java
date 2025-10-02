package com.example.shop.service;

import com.example.shop.Dto.ProductDto;
import com.example.shop.entity.Category;
import com.example.shop.entity.Product;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ProductService {

    void create(ProductDto product);

    ProductDto getProductDetail (Long id);

    List<ProductDto> getProductList();

    void updateProduct(Long id, ProductDto product) throws Exception;

}
