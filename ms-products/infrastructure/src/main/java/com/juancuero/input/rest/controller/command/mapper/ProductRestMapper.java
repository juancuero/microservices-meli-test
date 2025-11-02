package com.juancuero.input.rest.controller.command.mapper;

import com.juancuero.command.createProduct.CreateProductCommand;
import com.juancuero.input.rest.controller.command.request.CreateProductRequest;
import com.juancuero.input.rest.controller.command.response.ProductCompareResponse;
import com.juancuero.input.rest.controller.command.response.ProductResponse;
import com.juancuero.model.Product;
import com.juancuero.model.ProductWithSpecifications;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface ProductRestMapper {

    CreateProductCommand toCreateProductCommand(CreateProductRequest request);

    @Mappings({
            @Mapping(target = "uuid", source = "uuid"),
            @Mapping(target = "name", source = "name"),
            @Mapping(target = "description", source = "description"),
            @Mapping(target = "price", source = "price"),
            @Mapping(target = "createdAt", source = "createdAt"),
            @Mapping(target = "lastModifiedAt", source = "lastModifiedAt")
    })
    ProductResponse toResponse(Product product);

}
