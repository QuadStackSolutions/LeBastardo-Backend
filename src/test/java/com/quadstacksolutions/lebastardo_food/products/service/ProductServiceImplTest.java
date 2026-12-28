package com.quadstacksolutions.lebastardo_food.products.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.data.domain.Sort;

import com.quadstacksolutions.lebastardo_food.products.dto.ProductDTOResponse;
import com.quadstacksolutions.lebastardo_food.products.entity.ProductEntity;
import com.quadstacksolutions.lebastardo_food.products.mappers.ProductMapper;
import com.quadstacksolutions.lebastardo_food.products.repository.ProductRepository;

class ProductServiceImplTest {

    @Test
    void findAllRequestsActiveProductsByNameAndMapsEachResult() {
        ProductRepository productRepository = mock(ProductRepository.class);
        ProductMapper productMapper = mock(ProductMapper.class);
        ProductServiceImpl productService = new ProductServiceImpl(productRepository, productMapper);

        ProductEntity firstEntity = new ProductEntity();
        ProductEntity secondEntity = new ProductEntity();
        ProductDTOResponse firstResponse = response(1, "Apple");
        ProductDTOResponse secondResponse = response(2, "Zucchini");
        Sort nameAscending = Sort.by("name").ascending();

        when(productRepository.findAllByStatusTrue(nameAscending))
                .thenReturn(List.of(firstEntity, secondEntity));
        when(productMapper.toDto(firstEntity)).thenReturn(firstResponse);
        when(productMapper.toDto(secondEntity)).thenReturn(secondResponse);

        assertEquals(List.of(firstResponse, secondResponse), productService.findAllActive());

        verify(productRepository).findAllByStatusTrue(nameAscending);
        verify(productMapper).toDto(firstEntity);
        verify(productMapper).toDto(secondEntity);
    }

    @Test
    void findAllReturnsEmptyListWhenThereAreNoActiveProducts() {
        ProductRepository productRepository = mock(ProductRepository.class);
        ProductMapper productMapper = mock(ProductMapper.class);
        ProductServiceImpl productService = new ProductServiceImpl(productRepository, productMapper);

        when(productRepository.findAllByStatusTrue(Sort.by("name").ascending()))
                .thenReturn(List.of());

        assertEquals(List.of(), productService.findAllActive());

        verify(productRepository).findAllByStatusTrue(Sort.by("name").ascending());
        verifyNoInteractions(productMapper);
    }

    private ProductDTOResponse response(Integer id, String name) {
        return new ProductDTOResponse(id, name, null, "Category", true, null);
    }
}
