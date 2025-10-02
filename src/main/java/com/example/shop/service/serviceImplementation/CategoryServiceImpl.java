package com.example.shop.service.serviceImplementation;

import com.example.shop.entity.Category;
import com.example.shop.repository.CategoryRepository;
import com.example.shop.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    CategoryRepository repository;

    @Override
    public void create(Category category) {
        repository.save(category);
    }

    @Override
    public Category getCategory(Long id) {
        return repository.getById(id).equals(" ") ? null : repository.getById(id);
    }

    @Override
    public List<Category> getCategoryList() {
        return (repository.findAll().size()>0) ? repository.findAll() : Arrays.asList();
    }

    @Override
    public void updateCatergory(Long id, Category category) {
        Category existingcategory = repository.getById(id);
        category.setId(existingcategory.getId());
        repository.save(category);
    }
}
