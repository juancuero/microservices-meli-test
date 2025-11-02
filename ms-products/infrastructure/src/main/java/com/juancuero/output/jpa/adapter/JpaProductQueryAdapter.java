package com.juancuero.output.jpa.adapter;

import com.juancuero.model.Product;
import com.juancuero.model.pagination.PageBase;
import com.juancuero.model.pagination.Pagination;
import com.juancuero.output.jpa.entity.ProductEntity;
import com.juancuero.output.jpa.mapper.ProductEntityMapper;
import com.juancuero.output.jpa.repository.ProductJpaRepository;
import com.juancuero.port.output.ProductQueryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class JpaProductQueryAdapter implements ProductQueryRepository {

    private final ProductJpaRepository repository;
    private final ProductEntityMapper mapper;

    @Override
    public PageBase<Product> findAll(Pagination pagination) {
        Pageable pageable = PageRequest.of(pagination.getPage(), pagination.getSize());
        Page<ProductEntity> page = repository.findAll(pageable);

        return new PageBase<>(
                pagination.getPage(),
                pagination.getSize(),
                page.getTotalPages(),
                page.getTotalElements(),
                page.isEmpty(),
                page.getContent().stream()
                        .map(mapper::toDomain)
                        .collect(Collectors.toList())
        );
    }

    @Override
    public Optional<Product> findByUuid(UUID uuid) {
        return repository.findById(uuid).map(mapper::toDomain);
    }

    @Override
    public List<Product> findByUuids(List<UUID> uuids) {
        if (uuids.isEmpty()) {
            return List.of();
        }

        List<ProductEntity> entities = repository.findByUuidIn(uuids);
        return entities.stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }


}
