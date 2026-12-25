package com.quadstacksolutions.lebastardo_food.products.repository;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

import com.quadstacksolutions.lebastardo_food.products.entity.ProductEntity;

public interface ProductRepository extends JpaRepository<ProductEntity, Integer> {

        List<ProductEntity> findAllByStatusTrue(Sort sort);

}
