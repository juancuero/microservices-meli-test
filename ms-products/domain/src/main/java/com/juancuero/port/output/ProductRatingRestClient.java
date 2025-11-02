package com.juancuero.port.output;

import com.juancuero.model.ProductRatingsRequest;
import com.juancuero.model.ProductRatingResponse;

import java.util.List;

public interface ProductRatingRestClient {
    List<ProductRatingResponse> getRatingsByProductUuids(ProductRatingsRequest request);
}
