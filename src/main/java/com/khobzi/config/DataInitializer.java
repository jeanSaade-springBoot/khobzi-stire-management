package com.khobzi.config;

import com.khobzi.domain.*;
import com.khobzi.repository.CategoryRepository;
import com.khobzi.repository.ItemRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner seed(CategoryRepository categoryRepository,
                           ItemRepository itemRepository) {
        return args -> {
            if (itemRepository.count() > 0) return;

            Category ingredients = category("Ingredients");
            Category packaging = category("Packaging");
            Category utilities = category("Utilities");
            categoryRepository.saveAll(List.of(ingredients, packaging, utilities));

            itemRepository.saveAll(List.of(
                item("Tahini", UnitType.KG, ingredients),
                item("Semolina", UnitType.KG, ingredients),
                item("Flour", UnitType.KG, ingredients),
                item("Cheese", UnitType.KG, ingredients),
                item("Zaatar", UnitType.KG, ingredients),
                item("Paper", UnitType.PACK, packaging),
                item("Pizza Carton", UnitType.PIECE, packaging),
                item("Gas", UnitType.CYLINDER, utilities)
            ));
        };
    }

    private Category category(String name) {
        Category c = new Category();
        c.setName(name);
        return c;
    }

    private Item item(String name, UnitType unit, Category category) {
        Item i = new Item();
        i.setName(name);
        i.setDefaultUnit(unit);
        i.setCategory(category);
        return i;
    }
}
