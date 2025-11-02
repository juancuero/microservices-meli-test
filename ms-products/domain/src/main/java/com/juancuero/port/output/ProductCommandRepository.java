package com.juancuero.port.output;

import com.juancuero.model.Product;

import java.util.UUID;

public interface ProductCommandRepository {
    Product save(Product Product);

    Product update(UUID uuid, Product Product);

    void delete(UUID uuid);
}
