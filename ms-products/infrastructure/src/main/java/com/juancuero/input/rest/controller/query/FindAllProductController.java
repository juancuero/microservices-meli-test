package com.juancuero.input.rest.controller.query;

import com.juancuero.input.rest.controller.command.mapper.ProductRestMapper;
import com.juancuero.input.rest.controller.command.response.ProductResponse;
import com.juancuero.model.Product;
import com.juancuero.model.pagination.PageBase;
import com.juancuero.model.pagination.Pagination;
import com.juancuero.output.jpa.adapter.JpaProductQueryAdapter;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("products")
@AllArgsConstructor
public class FindAllProductController {

    private final JpaProductQueryAdapter productQueryAdapter;
    private final ProductRestMapper mapper;

    @GetMapping
    public ResponseEntity<PageBase<ProductResponse>> findAll(
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value = "size", defaultValue = "10") int size) {

        size = Math.max(size, 1);
        page = Math.max(page, 0);

        Pagination pagination = new Pagination(page, size, "", "");

        PageBase<Product> productPage = productQueryAdapter.findAll(pagination);

        PageBase<ProductResponse> response = new PageBase<>(
                productPage.getPage(),
                productPage.getSize(),
                productPage.getTotalPages(),
                productPage.getTotalElements(),
                productPage.isEmpty(),
                productPage.getContent().stream()
                        .map(mapper::toResponse)
                        .toList()
        );

        return ResponseEntity.ok(response);
    }
}
