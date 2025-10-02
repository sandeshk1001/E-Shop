package com.example.shop.service.serviceImplementation;

import com.example.shop.Dto.ProductDto;
import com.example.shop.entity.Category;
import com.example.shop.entity.Product;
import com.example.shop.repository.CategoryRepository;
import com.example.shop.repository.ProductRespository;
import com.example.shop.service.CategoryService;
import com.example.shop.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    ProductRespository respository;

    @Autowired
    CategoryRepository categoryRepository;

    @Override
    public void create(ProductDto productDto) {
        Category category = categoryRepository.findByName(productDto.getCategory().getName());
        productDto.setCategory(category);
        respository.save(getProduct(productDto));
    }

    public ProductDto getProductDto(Product product){
        return ProductDto.builder()
                .id(product.getId())
                .name(product.getName())
                .active(product.isActive())
                .category(product.getCategory())
                .dataCreated(product.getDataCreated())
                .description(product.getDescription())
                .imageUrl(product.getImageUrl())
                .sku(product.getSku())
                .lastUpdate(product.getLastUpdate())
                .unitPrice(product.getUnitPrice())
                .unitsInStock(product.getUnitsInStock())
                .build();
    }

    public Product getProduct(ProductDto productDto){
       return Product.builder()
                .name(productDto.getName())
                .active(productDto.isActive())
                .category(productDto.getCategory())
                .dataCreated(productDto.getDataCreated())
                .description(productDto.getDescription())
                .imageUrl(productDto.getImageUrl())
                .sku(productDto.getSku())
                .lastUpdate(productDto.getLastUpdate())
                .unitPrice(productDto.getUnitPrice())
                .unitsInStock(productDto.getUnitsInStock())
                .build();
    }

    @Override
    public ProductDto getProductDetail(Long id) {
        return getProductDto(respository.getById(id));
    }

    @Override
    public List<ProductDto> getProductList() {
        List<Product> product = respository.findAll();
        List<ProductDto> productDtoList =new ArrayList<>();
        for(Product p: product){
            productDtoList.add(getProductDto(p));
        }
        return productDtoList;
    }

    @Override
    public void updateProduct(Long id, ProductDto product1) throws Exception {
        Product product =getProduct(product1);
        Optional<Product> optionalProduct = respository.findById(id);
        if(optionalProduct.isEmpty()){
            throw new Exception("Product not found");
        }
        Product existingProduct = optionalProduct.get();
        product.setId(existingProduct.getId());
        respository.save(product);
    }
}
