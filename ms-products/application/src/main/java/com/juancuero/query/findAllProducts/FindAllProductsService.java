package com.juancuero.query.findAllProducts;


import com.juancuero.model.Product;
import com.juancuero.model.pagination.PageBase;
import com.juancuero.model.pagination.Pagination;
import com.juancuero.port.input.FindAllProductsQueryHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FindAllProductsService {

    private final FindAllProductsQueryHandler handler;

    public PageBase<Product> execute(Pagination pagination) {
        return handler.execute(pagination);
    }
}
