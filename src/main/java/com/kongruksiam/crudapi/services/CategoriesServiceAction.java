package com.kongruksiam.crudapi.services;

import com.kongruksiam.crudapi.entity.categories.Category;
import com.kongruksiam.crudapi.repository.CategoriesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoriesServiceAction implements CategoriesService  {
    private CategoriesRepository categoriesRepository;

    @Autowired
    public CategoriesServiceAction(CategoriesRepository categoriesRepository) {this.categoriesRepository = categoriesRepository;}

    @Override
    public Category save(Category category) {
        return categoriesRepository.save(category);
    }

    @Override
    public List<Category> findAll() {
        return  categoriesRepository.findAll();
    }

    @Override
    public Category findById(Integer id) {
        Optional<Category> category = categoriesRepository.findById(id);
        Category data = null;
        if(category.isPresent()){
            data = category.get();
        }else {
            throw new RuntimeException("Category not found");
        }
        return data;
    }

    @Override
    public void deleteById(Integer id) {

    }
}
