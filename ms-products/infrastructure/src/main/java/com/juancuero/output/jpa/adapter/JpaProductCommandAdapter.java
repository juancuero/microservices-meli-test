package com.juancuero.output.jpa.adapter;

import com.juancuero.model.Product;
import com.juancuero.output.jpa.entity.ProductEntity;
import com.juancuero.output.jpa.mapper.ProductEntityMapper;
import com.juancuero.output.jpa.repository.ProductJpaRepository;
import com.juancuero.port.output.ProductCommandRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class JpaProductCommandAdapter implements ProductCommandRepository {

    private final ProductJpaRepository repository;
    private final ProductEntityMapper mapper;

    @Override
    @Transactional
    public Product save(Product product) {
        ProductEntity entity = mapper.toEntity(product);
        ProductEntity saved = repository.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    @Transactional
    public Product update(UUID uuid, Product product) {
        ProductEntity existing = repository.findById(uuid).get();
        mapper.updateProductEntity(product, existing);
        ProductEntity updated = repository.save(existing);
        return mapper.toDomain(updated);
    }

    @Override
    @Transactional
    public void delete(UUID uuid) {
        repository.deleteById(uuid);
    }
}
