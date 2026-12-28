package com.quadstacksolutions.lebastardo_food.products.service;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.quadstacksolutions.lebastardo_food.products.dto.ProductDTOResponse;
import com.quadstacksolutions.lebastardo_food.products.mappers.ProductMapper;
import com.quadstacksolutions.lebastardo_food.products.repository.ProductRepository;

import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductServiceImpl implements ProductService{
    private final ProductRepository productRepository;
    private final ProductMapper productMapper;
    
    public ProductServiceImpl(ProductRepository productRepository, ProductMapper productMapper) {
        this.productRepository = productRepository;
        this.productMapper = productMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductDTOResponse> findAllActive() {
        return productRepository.findAllByStatusTrue(Sort.by("name").ascending())
            .stream()
            .map(productMapper::toDto)
            .toList();
    }

    
}
