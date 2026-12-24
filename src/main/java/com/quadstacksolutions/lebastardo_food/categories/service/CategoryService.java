package com.quadstacksolutions.lebastardo_food.categories.service;

import java.util.List;

import com.quadstacksolutions.lebastardo_food.categories.dto.CategoryResponseDTO;

public interface CategoryService {
    List<CategoryResponseDTO> findAllActive();
}
