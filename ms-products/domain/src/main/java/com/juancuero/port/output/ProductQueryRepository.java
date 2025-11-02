package com.juancuero.port.output;

import com.juancuero.model.Product;
import com.juancuero.model.pagination.PageBase;
import com.juancuero.model.pagination.Pagination;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ProductQueryRepository {
    PageBase<Product> findAll(Pagination pagination);

    Optional<Product> findByUuid(UUID uuid);

    List<Product> findByUuids(List<UUID> uuids);
}
