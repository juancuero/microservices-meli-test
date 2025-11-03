package com.juancuero.attributes.entrypoints.config

import com.fasterxml.jackson.databind.ObjectMapper
import com.fasterxml.jackson.databind.PropertyNamingStrategies
import org.springframework.context.annotation.Configuration
import jakarta.annotation.PostConstruct

@Configuration
class JacksonSnakeCaseConfig(
    private val objectMapper: ObjectMapper
) {

    @PostConstruct
    fun customize() {
        objectMapper.propertyNamingStrategy = PropertyNamingStrategies.SNAKE_CASE
    }
}
