package com.quadstacksolutions.lebastardo_food.categories.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.quadstacksolutions.lebastardo_food.categories.entity.CategoryEntity;

public interface CategoryRepository extends JpaRepository<CategoryEntity, Integer> {
    List<CategoryEntity> findAllByStatusTrue();
}
