package com.quadstacksolutions.lebastardo_food.products.mappers;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.quadstacksolutions.lebastardo_food.products.dto.ProductDTORequest;
import com.quadstacksolutions.lebastardo_food.products.dto.ProductDTOResponse;
import com.quadstacksolutions.lebastardo_food.products.entity.ProductEntity;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "category", ignore = true)
    ProductEntity toEntity(ProductDTORequest request);

    @Mapping(source = "category.name", target = "category")
    ProductDTOResponse toDto(ProductEntity entity);

    @Mapping(source = "category.name", target = "category")
    List<ProductDTOResponse> toDtoList(List<ProductEntity> entities);
}
