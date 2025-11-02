package com.juancuero.output.feign.client;

import com.juancuero.exception.ResourceNotFoundException;
import com.juancuero.model.ProductAttributesRequest;
import com.juancuero.model.ProductAttributesResponse;
import com.juancuero.port.output.ProductAttributeRestClient;
import feign.FeignException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ProductAttributeClientFeignImpl implements ProductAttributeRestClient {

    private final ProductAttributeClientFeign feignClient;

    @Override
    public List<ProductAttributesResponse> getAttributesByProductUuids(ProductAttributesRequest request) {
        try {
            ResponseEntity<List<ProductAttributesResponse>> response = feignClient.getProductAttributesByUuids(request);
            return response.getBody();
        } catch (FeignException.NotFound e) {
            throw new ResourceNotFoundException("No se encontraron especificaciones para los productos solicitados");
        } catch (FeignException e) {
            throw new ResponseStatusException(
                    HttpStatus.valueOf(e.status()),
                    "Error al consultar los atributos de producto: " + e.contentUTF8(),
                    e
            );
        }
    }
}
