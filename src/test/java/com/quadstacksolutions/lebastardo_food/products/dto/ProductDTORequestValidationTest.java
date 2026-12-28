package com.quadstacksolutions.lebastardo_food.products.dto;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Set;
import java.util.stream.Collectors;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;

class ProductDTORequestValidationTest {

    private static ValidatorFactory validatorFactory;
    private static Validator validator;

    @BeforeAll
    static void createValidator() {
        validatorFactory = Validation.buildDefaultValidatorFactory();
        validator = validatorFactory.getValidator();
    }

    @AfterAll
    static void closeValidatorFactory() {
        validatorFactory.close();
    }

    @Test
    void acceptsValidRequestAtMaximumNameLengthWithOptionalFieldsOmitted() {
        ProductDTORequest request = new ProductDTORequest(
                "P".repeat(150),
                null,
                null,
                true,
                7);

        assertTrue(validator.validate(request).isEmpty());
    }

    @Test
    void rejectsBlankNameAndMissingRequiredFields() {
        ProductDTORequest request = new ProductDTORequest(" ", null, null, null, null);

        Set<String> invalidFields = validator.validate(request).stream()
                .map(violation -> violation.getPropertyPath().toString())
                .collect(Collectors.toSet());

        assertEquals(Set.of("name", "status", "categoryId"), invalidFields);
    }

    @Test
    void rejectsNameLongerThanMaximumLength() {
        ProductDTORequest request = new ProductDTORequest(
                "P".repeat(151),
                null,
                null,
                false,
                7);

        assertTrue(validator.validate(request).stream()
                .anyMatch(violation -> violation.getPropertyPath().toString().equals("name")));
    }
}
