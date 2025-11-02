package com.juancuero.model;

import com.juancuero.model.abstracts.BaseModel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Getter
@SuperBuilder
@NoArgsConstructor
public class Product extends BaseModel {
    private String name;
    private String description;
    private double price;
}
