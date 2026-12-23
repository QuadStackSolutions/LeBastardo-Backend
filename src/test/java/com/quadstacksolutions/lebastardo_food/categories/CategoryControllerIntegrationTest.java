package com.quadstacksolutions.lebastardo_food.categories;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import com.quadstacksolutions.lebastardo_food.TestcontainersConfiguration;
import com.quadstacksolutions.lebastardo_food.categories.entity.CategoryEntity;
import com.quadstacksolutions.lebastardo_food.categories.repository.CategoryRepository;

@Import(TestcontainersConfiguration.class)
@ActiveProfiles("test")
@SpringBootTest
@AutoConfigureMockMvc
class CategoryControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private CategoryRepository categoryRepository;

    @BeforeEach
    void clearCategories() {
        categoryRepository.deleteAll();
    }

    @Test
    void getCategoriesReturnsOnlyActiveCategories() throws Exception {
        categoryRepository.save(category("Active category", true));
        categoryRepository.save(category("Inactive category", false));

        mockMvc.perform(get("/api/v1/categories"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].name").value("Active category"))
                .andExpect(jsonPath("$[0].status").value(true));
    }

    @Test
    void getCategoriesReturnsEmptyArrayWhenThereAreNoActiveCategories() throws Exception {
        categoryRepository.save(category("Inactive category", false));

        mockMvc.perform(get("/api/v1/categories"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(0)));
    }

    private CategoryEntity category(String name, boolean status) {
        CategoryEntity category = new CategoryEntity();
        category.setName(name);
        category.setStatus(status);
        return category;
    }
}