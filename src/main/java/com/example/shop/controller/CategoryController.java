package com.example.shop.controller;

import com.example.shop.comman.ApiResponse;
import com.example.shop.entity.Category;
import com.example.shop.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("category")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class CategoryController {

    @Autowired
    CategoryService categoryService;

    @PostMapping("/create")
    public ResponseEntity<ApiResponse> create(@RequestBody Category category){
        categoryService.create(category);
        return new ResponseEntity<>(new ApiResponse(true,"Created new category"), HttpStatus.CREATED);
    }

    @GetMapping("/getall")
    public List<Category> getCategoryList(){
        return categoryService.getCategoryList();
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse> updateCategory(@PathVariable Long id,@RequestBody Category category){
        if(categoryService.getCategory(id).equals(null))
            return new ResponseEntity<>(new ApiResponse(false,"Id not Found"),HttpStatus.NOT_FOUND);
        categoryService.updateCatergory(id ,category);
        return new ResponseEntity<>(new ApiResponse(true,"Category updated"),HttpStatus.OK);
    }
}

