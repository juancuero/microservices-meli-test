package com.juancuero.output.feign.client;

import com.juancuero.exception.ResourceNotFoundException;
import com.juancuero.model.ProductRatingsRequest;
import com.juancuero.model.ProductRatingResponse;
import com.juancuero.port.output.ProductRatingRestClient;
import feign.FeignException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ProductRatingClientFeignImpl implements ProductRatingRestClient {

    private final ProductRatingClientFeign feignClient;

    @Override
    public List<ProductRatingResponse> getRatingsByProductUuids(ProductRatingsRequest request) {
        try {
            ResponseEntity<List<ProductRatingResponse>> response = feignClient.getRatingsByProductUuids(request);
            return response.getBody();
        } catch (FeignException.NotFound e) {
            throw new ResourceNotFoundException("No se encontraron ratings para los productos solicitados");
        } catch (FeignException e) {
            throw new ResponseStatusException(
                    HttpStatus.valueOf(e.status()),
                    "Error al consultar los ratings de producto: " + e.contentUTF8(),
                    e
            );
        }
    }
}
