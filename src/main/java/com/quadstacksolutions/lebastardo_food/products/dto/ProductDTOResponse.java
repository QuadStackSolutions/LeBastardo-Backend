package com.quadstacksolutions.lebastardo_food.products.dto;

public record ProductDTOResponse(
    Integer id,
    String name,
    String description,
    String category,
    Boolean status,
    String imageUrl
) {
    
}
