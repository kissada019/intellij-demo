package com.kongruksiam.crudapi.repository;

import com.kongruksiam.crudapi.entity.categories.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriesRepository extends JpaRepository<Category, Integer> {
}
