package com.juancuero.model;

import java.util.UUID;

public record AttributeValue(
        UUID uuid,
        String value
) {
}