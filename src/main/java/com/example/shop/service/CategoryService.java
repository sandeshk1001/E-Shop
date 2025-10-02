package com.example.shop.service;

import com.example.shop.entity.Category;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface CategoryService {

    void create(Category category);

    Category getCategory (Long id);

    List<Category> getCategoryList();

    void updateCatergory(Long id, Category category);
}
