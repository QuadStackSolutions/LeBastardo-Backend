package com.quadstacksolutions.lebastardo_food.categories.mappers;

import org.mapstruct.Mapper;

import com.quadstacksolutions.lebastardo_food.categories.entity.CategoryEntity;
import com.quadstacksolutions.lebastardo_food.categories.dto.CategoryResponseDTO;

@Mapper(componentModel = "spring")
public interface CategoryMapper {
    CategoryResponseDTO toResponse(CategoryEntity category);
}