package com.juancuero.port.output;


import com.juancuero.model.ProductAttributesRequest;
import com.juancuero.model.ProductAttributesResponse;

import java.util.List;

public interface ProductAttributeRestClient {

    List<ProductAttributesResponse> getAttributesByProductUuids(ProductAttributesRequest request);
}
