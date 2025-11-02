package com.juancuero.output.kafka;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.juancuero.model.ProductCreationEvent;
import com.juancuero.port.output.ProductProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class KafkaProductProducer implements ProductProducer {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;
    private static final String TOPIC = "product";

    @Override
    public void dispatchProductCreationEvent(ProductCreationEvent data) {
        try {
            String eventAsString = objectMapper.writeValueAsString(data);
            kafkaTemplate.send(TOPIC + ".created", eventAsString);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
    }
}
