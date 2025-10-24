package org.design.patterns.structural.criteria;

import org.design.patterns.structural.criteria.models.Category;
import org.design.patterns.structural.criteria.models.Product;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Month;
import java.util.List;

public class ProductFactory {
    public List<Product> createProducts() {

        return List.of(
                new Product("1", "iPhone", BigDecimal.valueOf(100_000),
                        LocalDate.of(2025, Month.SEPTEMBER, 9), Category.ELECTRONICS),
                new Product("2", "Samsung Galaxy", BigDecimal.valueOf(80_000),
                        LocalDate.of(2025, Month.AUGUST, 12), Category.ELECTRONICS),
                new Product("3", "LG Television", BigDecimal.valueOf(30_000),
                        LocalDate.of(2020, Month.JANUARY, 9), Category.ELECTRONICS),
                new Product("4", "Xiaomi Phone", BigDecimal.valueOf(10_000),
                        LocalDate.of(2024, Month.MARCH, 22), Category.ELECTRONICS),
                new Product("5", "T shirt", BigDecimal.valueOf(1_000),
                        LocalDate.of(2022, Month.FEBRUARY, 18), Category.CLOTHING),
                new Product("6", "iPhone", BigDecimal.valueOf(100_000),
                        LocalDate.of(2025, Month.SEPTEMBER, 9), Category.ELECTRONICS),
                new Product("7", "iPhone", BigDecimal.valueOf(100_000),
                        LocalDate.of(2025, Month.SEPTEMBER, 9), Category.ELECTRONICS),
                new Product("8", "iPhone", BigDecimal.valueOf(100_000),
                        LocalDate.of(2025, Month.SEPTEMBER, 9), Category.ELECTRONICS),
                new Product("9", "iPhone", BigDecimal.valueOf(100_000),
                        LocalDate.of(2025, Month.SEPTEMBER, 9), Category.ELECTRONICS),
                new Product("10", "iPhone", BigDecimal.valueOf(100_000),
                        LocalDate.of(2025, Month.SEPTEMBER, 9), Category.ELECTRONICS),
                new Product("11", "iPhone", BigDecimal.valueOf(100_000),
                        LocalDate.of(2025, Month.SEPTEMBER, 9), Category.ELECTRONICS),
                new Product("12", "iPhone", BigDecimal.valueOf(100_000),
                        LocalDate.of(2025, Month.SEPTEMBER, 9), Category.ELECTRONICS),
                new Product("1", "iPhone", BigDecimal.valueOf(100_000),
                        LocalDate.of(2025, Month.SEPTEMBER, 9), Category.ELECTRONICS),
                new Product("1", "iPhone", BigDecimal.valueOf(100_000),
                        LocalDate.of(2025, Month.SEPTEMBER, 9), Category.ELECTRONICS)
        );
    }
}
