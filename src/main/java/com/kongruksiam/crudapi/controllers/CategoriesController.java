package com.kongruksiam.crudapi.controllers;


import com.kongruksiam.crudapi.entity.categories.Category;
import com.kongruksiam.crudapi.services.CategoriesService;
import com.kongruksiam.crudapi.services.PlantService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CategoriesController {
    private CategoriesService categoriesService;

    public CategoriesController(CategoriesService categoriesService) {this.categoriesService = categoriesService;}

    @PostMapping("/categories")
    public Category addCategory(@RequestBody Category category) {
        category.setCategoryId(0);
        return categoriesService.save(category);
    }

    @GetMapping("/categories")
    public List<Category> getAllCategories() {return categoriesService.findAll();}

    @GetMapping("/categories/{id}")
    public Category getCategoryById(@PathVariable int id) {return categoriesService.findById(id);}

    @PutMapping("/categories")
    public Category updateCategory(@RequestBody Category category) {return categoriesService.save(category);}

    @DeleteMapping("/categories/{id}")
    public String deleteCategory(@PathVariable int id) {
        Category myCategory = categoriesService.findById(id);
        if (myCategory == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Category not found");
        }

        categoriesService.deleteById(id);
        return "ลบประเภทหมวดหมู่ " + myCategory.getName() + " เรียบร้อยแล้ว";
    }
}
