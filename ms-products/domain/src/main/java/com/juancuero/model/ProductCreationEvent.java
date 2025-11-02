package com.juancuero.model;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ProductCreationEvent {

    private UUID productUuid;
    private UUID categoryUuid;
    private List<AttributeValue> attributes;
}
