package com.juancuero.output.feign.client;


import com.juancuero.model.ProductAttributesRequest;
import com.juancuero.model.ProductAttributesResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@FeignClient(name = "ms-product-attributes", url = "${ms.product-attributes.url}")
public interface ProductAttributeClientFeign {

    @PostMapping("/product-attributes/batch")
    ResponseEntity<List<ProductAttributesResponse>> getProductAttributesByUuids(
            @RequestBody ProductAttributesRequest request
    );
}
