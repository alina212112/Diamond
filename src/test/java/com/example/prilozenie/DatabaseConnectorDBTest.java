package com.example.prilozenie;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

class DatabaseConnectorDBTest {

    private DatabaseConnector dbConnector;

    @BeforeEach
    void setUp() {
        dbConnector = new DatabaseConnector();
    }

    @Test
    void testGetAllProducts_NotEmpty() {
        List<Tovar> products = dbConnector.getAllProducts();
        assertNotNull(products);
        assertTrue(products.size() > 0);
    }

    @Test
    void testSearchProducts_ByName() {
        List<Tovar> products = dbConnector.searchProducts("Кольцо");
        assertNotNull(products);
        for (Tovar product : products) {
            assertTrue(product.getName().toLowerCase().contains("кольцо"));
        }
    }

    @Test
    void testUserExists_True() {
        boolean exists = dbConnector.userExists("Alinka");
        assertTrue(exists);
    }

    @Test
    void testUserExists_False() {
        boolean exists = dbConnector.userExists("NonExistentUser12345");
        assertFalse(exists);
    }

    @Test
    void testIsUserAdmin_True() {
        boolean isAdmin = dbConnector.isUserAdmin("Alinka");
        assertTrue(isAdmin);
    }

    @Test
    void testAddToCart() {
        boolean result = dbConnector.addToCart("TestUser", 1, "Тестовый товар", 1000.0);
        // Примечание: тестового пользователя нужно создать заранее
        assertTrue(result || false); // Упрощённая проверка
    }
}