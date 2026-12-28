package com.quadstacksolutions.lebastardo_food.products;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.AfterEach;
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
import com.quadstacksolutions.lebastardo_food.products.entity.ProductEntity;
import com.quadstacksolutions.lebastardo_food.products.repository.ProductRepository;

@Import(TestcontainersConfiguration.class)
@ActiveProfiles("test")
@SpringBootTest
@AutoConfigureMockMvc
class ProductControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private ProductRepository productRepository;

    @BeforeEach
    @AfterEach
    void clearProductsAndCategories() {
        productRepository.deleteAll();
        categoryRepository.deleteAll();
    }

    @Test
    void getProductsReturnsActiveProductsSortedByNameWithCategoryNames() throws Exception {
        CategoryEntity grill = category("Grill");
        CategoryEntity desserts = category("Desserts");
        categoryRepository.save(grill);
        categoryRepository.save(desserts);

        ProductEntity zucchini = product("Zucchini burger", "Grilled zucchini", "zucchini.png", true, grill);
        ProductEntity inactive = product("A hidden product", "Not for sale", "hidden.png", false, grill);
        ProductEntity apple = product("Apple tart", "Baked daily", "apple.png", true, desserts);
        productRepository.save(zucchini);
        productRepository.save(inactive);
        productRepository.save(apple);

        mockMvc.perform(get("/api/v1/products"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].id").value(apple.getId()))
                .andExpect(jsonPath("$[0].name").value("Apple tart"))
                .andExpect(jsonPath("$[0].description").value("Baked daily"))
                .andExpect(jsonPath("$[0].imageUrl").value("apple.png"))
                .andExpect(jsonPath("$[0].category").value("Desserts"))
                .andExpect(jsonPath("$[0].status").value(true))
                .andExpect(jsonPath("$[1].id").value(zucchini.getId()))
                .andExpect(jsonPath("$[1].name").value("Zucchini burger"))
                .andExpect(jsonPath("$[1].category").value("Grill"))
                .andExpect(jsonPath("$[1].status").value(true));
    }

    @Test
    void getProductsReturnsEmptyArrayWhenThereAreNoActiveProducts() throws Exception {
        CategoryEntity category = category("Grill");
        categoryRepository.save(category);
        productRepository.save(product("Inactive burger", null, null, false, category));

        mockMvc.perform(get("/api/v1/products"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(0)));
    }

    private CategoryEntity category(String name) {
        CategoryEntity category = new CategoryEntity();
        category.setName(name);
        category.setStatus(true);
        return category;
    }

    private ProductEntity product(
            String name,
            String description,
            String imageUrl,
            boolean status,
            CategoryEntity category) {
        ProductEntity product = new ProductEntity();
        product.setName(name);
        product.setDescription(description);
        product.setImageUrl(imageUrl);
        product.setStatus(status);
        product.setCategory(category);
        return product;
    }
}
