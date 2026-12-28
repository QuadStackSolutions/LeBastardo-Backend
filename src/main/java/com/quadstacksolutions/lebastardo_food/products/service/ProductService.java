package com.quadstacksolutions.lebastardo_food.products.service;

import java.util.List;

import com.quadstacksolutions.lebastardo_food.products.dto.ProductDTOResponse;

public interface ProductService {
    List<ProductDTOResponse> findAllActive();
}
