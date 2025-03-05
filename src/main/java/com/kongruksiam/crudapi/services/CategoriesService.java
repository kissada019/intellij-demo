package com.kongruksiam.crudapi.services;

import com.kongruksiam.crudapi.entity.categories.Category;

import java.util.List;

public interface CategoriesService {
    Category save(Category category);
    List<Category> findAll();
    Category findById(Integer id);
    void deleteById(Integer id);

}
