package com.example.shop.controller;

import com.example.shop.Dto.ProductDto;
import com.example.shop.comman.ApiResponse;
import com.example.shop.entity.Category;
import com.example.shop.repository.CategoryRepository;
import com.example.shop.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/product")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class ProductController {

    @Autowired
    ProductService service;

    @Autowired
    CategoryRepository categoryRepository;

    @PostMapping("/create")
    public ResponseEntity<ApiResponse> create(@RequestBody ProductDto productDto, HttpServletRequest request){
        Optional<Category> categoryOption = categoryRepository.findById(productDto.getCategory().getId());
        if(categoryOption.isEmpty())
            return new ResponseEntity<>(new ApiResponse(false,"Category not present"), HttpStatus.BAD_REQUEST);
        service.create(productDto);
        return new ResponseEntity<>(new ApiResponse(true,"Product created"), HttpStatus.CREATED);
    }

    @GetMapping("/getall")
    public ResponseEntity<List<ProductDto>>  getProductList(){
        return new ResponseEntity<>(service.getProductList(),HttpStatus.OK);
    }

    @GetMapping("/getProduct/{id}")
    public ResponseEntity<ProductDto>  getProductDetail(@PathVariable String id){
//        System.out.println("Product Id "+Long.parseLong(id));
        return new ResponseEntity(service.getProductDetail(Long.parseLong(id)),HttpStatus.OK);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse> updateProduct(@PathVariable Long id,@RequestBody ProductDto productDto) throws Exception {
        Optional<Category> categoryOption = categoryRepository.findById(productDto.getCategory().getId());
        if(categoryOption.isEmpty())
            return new ResponseEntity<>(new ApiResponse( false,"Category not found"),HttpStatus.NOT_FOUND);
        service.updateProduct(id,productDto);
        return new ResponseEntity<>(new ApiResponse(true,"Product updated"),HttpStatus.OK);
    }

}
