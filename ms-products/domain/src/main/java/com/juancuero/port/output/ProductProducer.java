package com.juancuero.port.output;

import com.juancuero.model.ProductCreationEvent;

public interface ProductProducer {
    void dispatchProductCreationEvent(ProductCreationEvent event);
}
