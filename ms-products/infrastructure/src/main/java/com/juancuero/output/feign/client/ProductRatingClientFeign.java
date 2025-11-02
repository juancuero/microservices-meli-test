package com.juancuero.output.feign.client;

import com.juancuero.model.ProductRatingsRequest;
import com.juancuero.model.ProductRatingResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@FeignClient(name = "ms-product-ratings", url = "${ms.product-ratings.url}")
public interface ProductRatingClientFeign {

    @PostMapping("/ratings/bulk")
    ResponseEntity<List<ProductRatingResponse>> getRatingsByProductUuids(
            @RequestBody ProductRatingsRequest request
    );
}
