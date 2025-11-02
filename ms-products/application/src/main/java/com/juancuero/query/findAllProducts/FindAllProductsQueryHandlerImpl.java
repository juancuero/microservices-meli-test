package com.juancuero.query.findAllProducts;

import com.juancuero.model.Product;
import com.juancuero.model.pagination.PageBase;
import com.juancuero.model.pagination.Pagination;
import com.juancuero.port.input.FindAllProductsQueryHandler;
import com.juancuero.port.output.ProductQueryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FindAllProductsQueryHandlerImpl implements FindAllProductsQueryHandler {

    private final ProductQueryRepository repository;

    @Override
    public PageBase<Product> execute(Pagination pagination) {
        return repository.findAll(pagination);
    }
}
