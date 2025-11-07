package com.example.cafe;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Collection;

/**
 * REST Controller for Menu Management.
 * GET /api/menu - returns all menu items (seeded on first call).
 */

@RestController
@RequestMapping("/api/menu")
public class MenuController {
    private static boolean menuSeeded = false;

    @Autowired
    private ApplicationContext applicationContext;

    /**
     * GET /api/menu
     * Returns all menu items. Seeds the menu on first call using factories.
     */
    @GetMapping
    public Collection<Models.Product> getMenu() {
        // Seed menu on first call
        if (!menuSeeded) {
            seedMenu();
            menuSeeded = true;
        }
        return InMemoryDatabase.getInstance().getAllProducts();
    }

    // Seed menu using factory pattern
    private void seedMenu() {
        InMemoryDatabase db = InMemoryDatabase.getInstance();
        ProductFactory.DrinkFactory drinkFactory = new ProductFactory.DrinkFactory();
        ProductFactory.FoodFactory foodFactory = new ProductFactory.FoodFactory();

        // Create drinks using DrinkFactory
        Models.Product espresso = drinkFactory.createProduct(
                db.nextProductId(), "Espresso", 2.50
        );
        Models.Product cappuccino = drinkFactory.createProduct(
                db.nextProductId(), "Cappuccino", 3.50
        );
        Models.Product latte = drinkFactory.createProduct(
                db.nextProductId(), "Latte", 4.00
        );

        // Create food items using FoodFactory
        Models.Product croissant = foodFactory.createProduct(
                db.nextProductId(), "Croissant", 3.00
        );
        Models.Product sandwich = foodFactory.createProduct(
                db.nextProductId(), "Sandwich", 5.50
        );

        db.addProduct(espresso);
        db.addProduct(cappuccino);
        db.addProduct(latte);
        db.addProduct(croissant);
        db.addProduct(sandwich);

        System.out.println("[MENU] Seeded 5 menu items using factory pattern.");
    }
}
