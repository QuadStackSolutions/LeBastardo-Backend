package com.quadstacksolutions.lebastardo_food.categories.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.quadstacksolutions.lebastardo_food.categories.dto.CategoryResponseDTO;
import com.quadstacksolutions.lebastardo_food.categories.mappers.CategoryMapper;
import com.quadstacksolutions.lebastardo_food.categories.repository.CategoryRepository;

@Service
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    public CategoryServiceImpl(
            CategoryRepository categoryRepository,
            CategoryMapper categoryMapper) {
        this.categoryRepository = categoryRepository;
        this.categoryMapper = categoryMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<CategoryResponseDTO> findAllActive() {
        return categoryRepository.findAllByStatusTrue()
                .stream()
                .map(categoryMapper::toResponse)
                .toList();
    }
}
