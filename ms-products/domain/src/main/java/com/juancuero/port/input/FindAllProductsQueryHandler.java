package com.juancuero.port.input;


import com.juancuero.model.Product;
import com.juancuero.model.pagination.PageBase;
import com.juancuero.model.pagination.Pagination;

public interface FindAllProductsQueryHandler {
    PageBase<Product> execute(Pagination pagination);
}