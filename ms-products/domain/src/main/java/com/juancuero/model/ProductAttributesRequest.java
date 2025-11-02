package com.juancuero.model;

import java.util.List;
import java.util.UUID;

public record ProductAttributesRequest(
        List<UUID> productIds
) {}
