package com.productservice.DTO;

import java.math.BigDecimal;

public record ProductRequest(
        String name,
        String description,
        String sku,
        BigDecimal price,
        Integer stockQuantity
) {
}
