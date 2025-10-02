package com.example.shop.repository;


import com.example.shop.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.web.bind.annotation.CrossOrigin;


@RepositoryRestResource(collectionResourceRel = "productCategory", path="product-category")
public interface CategoryRepository extends JpaRepository<Category,Long> {

    Category findByName(String name);

}
