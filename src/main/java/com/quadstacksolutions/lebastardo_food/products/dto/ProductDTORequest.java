package com.quadstacksolutions.lebastardo_food.products.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ProductDTORequest(
    @NotBlank @Size(max = 150) String name,
    String description,
    String imageUrl,
    @NotNull Boolean status,
    @NotNull Integer categoryId
    
) {}
