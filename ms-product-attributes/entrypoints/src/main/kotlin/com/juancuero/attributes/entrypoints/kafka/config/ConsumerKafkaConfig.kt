package com.juancuero.attributes.entrypoints.kafka.config

import com.fasterxml.jackson.databind.ObjectMapper
import com.juancuero.attributes.domain.model.ProductCreatedEvent
import org.apache.kafka.common.serialization.StringDeserializer
import org.springframework.boot.autoconfigure.kafka.KafkaProperties
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory
import org.springframework.kafka.core.DefaultKafkaConsumerFactory
import org.springframework.kafka.support.serializer.ErrorHandlingDeserializer
import org.springframework.kafka.support.serializer.JsonDeserializer

@Configuration
class ConsumerKafkaConfig(private val objectMapper: ObjectMapper) {

    @Bean(name = ["config.kafka.consumerFactory"])
    fun consumerFactory(kafkaProperties: KafkaProperties): ConcurrentKafkaListenerContainerFactory<String, ProductCreatedEvent> {
        val containerFactory = ConcurrentKafkaListenerContainerFactory<String, ProductCreatedEvent>()
        val errorHandlingDeserializer = ErrorHandlingDeserializer(
            JsonDeserializer(ProductCreatedEvent::class.java, objectMapper)
        )
        val consumerFactory = DefaultKafkaConsumerFactory(
            KafkaConfig.getConfig(kafkaProperties),
            StringDeserializer(),
            errorHandlingDeserializer
        )
        containerFactory.consumerFactory = consumerFactory
        return containerFactory
    }
}
