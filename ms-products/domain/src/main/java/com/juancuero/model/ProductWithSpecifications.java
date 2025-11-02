package com.juancuero.model;


import java.util.List;
import java.util.UUID;

public record ProductWithSpecifications(
        UUID uuid,
        String name,
        String description,
        double price,
        List<Specification> specifications,
        double rating
) {
    public record Specification(String name, String value) {}
}
