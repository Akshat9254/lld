package org.design.patterns.structural.criteria;

import org.design.patterns.structural.criteria.models.Category;
import org.design.patterns.structural.criteria.models.Product;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.List;

public class CriteriaDemo {
    public static void main(String[] args) {
        ProductFactory productFactory = new ProductFactory();
        List<Product> products = productFactory.createProducts();

        Criteria<Product> lessThanEqualTo10000Criteria = productList -> productList.stream()
                .filter(p -> p.price().compareTo(BigDecimal.valueOf(10_000)) <= 0)
                .toList();

        Criteria<Product> electronicsCriteria = productList -> productList.stream()
                .filter(p -> p.category().equals(Category.ELECTRONICS))
                .toList();

        Criteria<Product> clothingCriteria = productList -> productList.stream()
                .filter(p -> p.category().equals(Category.CLOTHING))
                .toList();

        Criteria<Product> criteria = Criteria
                .and(List.of(lessThanEqualTo10000Criteria, electronicsCriteria))
                .or(clothingCriteria);
        Collection<Product> matched = criteria.match(products);
        matched.forEach(System.out::println);
    }
}
