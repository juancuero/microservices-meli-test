package com.juancuero.attributes.entrypoints.kafka.consumer

import com.juancuero.attributes.application.service.ProductAttributeValueService
import com.juancuero.attributes.domain.model.ProductCreatedEvent
import org.slf4j.LoggerFactory
import org.springframework.kafka.annotation.KafkaListener
import org.springframework.stereotype.Component

@Component
class ProductCreatedConsumer(
    private val attributeValueService: ProductAttributeValueService
) {

    private val logger = LoggerFactory.getLogger(this::class.java)

    @KafkaListener(
        topics = ["product.created"],
        groupId = "product-attributes-group",
        containerFactory = "config.kafka.consumerFactory"
    )
    fun consume(event: ProductCreatedEvent) {
        logger.info("✅ ProductCreatedEvent received: {}", event)

        val valuesMap = event.attributes.associate { it.uuid to it.value }

        val saved = attributeValueService.assignAttributesToProduct(
            productId = event.productUuid,
            categoryId = event.categoryUuid,
            values = valuesMap
        )

        logger.info("💾 Attributes assigned to product {} -> {} entries saved", event.productUuid, saved.size)
    }
}
