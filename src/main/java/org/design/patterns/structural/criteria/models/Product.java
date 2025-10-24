package org.design.patterns.structural.criteria.models;

import java.math.BigDecimal;
import java.time.LocalDate;

public record Product(
        String id,
        String name,
        BigDecimal price,
        LocalDate createdAt,
        Category category
) {
}
