package com.juancuero.query.compareProducts;

import com.juancuero.model.Product;
import com.juancuero.model.ProductAttributesRequest;
import com.juancuero.model.ProductAttributesResponse;
import com.juancuero.model.ProductRatingsRequest;
import com.juancuero.model.ProductWithSpecifications;
import com.juancuero.port.output.ProductAttributeRestClient;
import com.juancuero.port.output.ProductQueryRepository;
import com.juancuero.port.output.ProductRatingRestClient;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

@Service
@RequiredArgsConstructor
public class CompareProductsService {

    private final ProductQueryRepository productRepository;
    private final ProductAttributeRestClient productAttributeClient;
    private final ProductRatingRestClient productRatingClient;

    @Async
    public CompletableFuture<List<Product>> getProducts(List<UUID> uuids) {
        try {
            List<Product> products = productRepository.findByUuids(uuids);
            return CompletableFuture.completedFuture(products);
        } catch (Exception e) {
            return CompletableFuture.completedFuture(Collections.emptyList());
        }
    }

    @Async
    public CompletableFuture<Map<UUID, List<ProductWithSpecifications.Specification>>> getSpecifications(List<UUID> uuids) {
        try {
            ProductAttributesRequest request = new ProductAttributesRequest(uuids);
            List<ProductAttributesResponse> responseList = productAttributeClient.getAttributesByProductUuids(request);

            Map<UUID, List<ProductWithSpecifications.Specification>> specsMap = new HashMap<>();
            responseList.forEach(res -> {
                UUID productId = UUID.fromString(res.productId());
                List<ProductWithSpecifications.Specification> specs = res.specifications().stream()
                        .map(s -> new ProductWithSpecifications.Specification(s.name(), s.value()))
                        .toList();
                specsMap.put(productId, specs);
            });

            return CompletableFuture.completedFuture(specsMap);

        } catch (Exception e) {
            return CompletableFuture.completedFuture(Collections.emptyMap());
        }
    }

    @Async
    public CompletableFuture<Map<UUID, Double>> getRatings(List<UUID> uuids) {
        try {
            ProductRatingsRequest request = new ProductRatingsRequest(uuids);
            var ratingsResponse = productRatingClient.getRatingsByProductUuids(request);

            Map<UUID, Double> ratingMap = new HashMap<>();
            ratingsResponse.forEach(r -> ratingMap.put(UUID.fromString(r.product_uuid()), r.rating()));

            return CompletableFuture.completedFuture(ratingMap);

        } catch (Exception e) {
            return CompletableFuture.completedFuture(Collections.emptyMap());
        }
    }

    public List<ProductWithSpecifications> execute(List<UUID> uuids) {
        try {
            CompletableFuture<List<Product>> productsFuture = getProducts(uuids);
            CompletableFuture<Map<UUID, List<ProductWithSpecifications.Specification>>> specsFuture = getSpecifications(uuids);
            CompletableFuture<Map<UUID, Double>> ratingsFuture = getRatings(uuids);

            CompletableFuture.allOf(productsFuture, specsFuture, ratingsFuture).join();

            List<Product> products = productsFuture.get();
            Map<UUID, List<ProductWithSpecifications.Specification>> specs = specsFuture.get();
            Map<UUID, Double> ratings = ratingsFuture.get();

            return products.stream()
                    .map(p -> new ProductWithSpecifications(
                            p.getUuid(),
                            p.getName(),
                            p.getDescription(),
                            p.getPrice(),
                            specs.getOrDefault(p.getUuid(), List.of()),
                            ratings.getOrDefault(p.getUuid(), 0.0)
                    ))
                    .toList();

        } catch (InterruptedException | ExecutionException e) {
            Thread.currentThread().interrupt();
            return Collections.emptyList();
        }
    }
}
