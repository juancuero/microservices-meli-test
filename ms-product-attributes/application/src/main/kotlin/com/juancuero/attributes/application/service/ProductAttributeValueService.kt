package com.juancuero.attributes.application.service

import com.juancuero.attributes.domain.model.ProductAttributeValue
import com.juancuero.attributes.domain.model.ProductAttributesResponse
import com.juancuero.attributes.domain.repository.AttributeRepository
import com.juancuero.attributes.domain.repository.ProductAttributeValueRepository
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service
import java.util.*

@Service
class ProductAttributeValueService(
    private val repository: ProductAttributeValueRepository,
    private val attributeRepository: AttributeRepository,
) {
    private val logger = LoggerFactory.getLogger(ProductAttributeValueService::class.java)

    fun assignAttributesToProduct(
        productId: UUID,
        categoryId: UUID,
        values: Map<UUID, String>
    ): List<ProductAttributeValue> {
        logger.info("Assigning attributes to product {} for category {}", productId, categoryId)
        val entities = values.map { (attributeId, value) ->
            ProductAttributeValue(
                productId = productId,
                categoryId = categoryId,
                attributeId = attributeId,
                value = value
            )
        }
        return repository.saveAll(entities)
    }

    fun getProductAttributes(productId: UUID): List<ProductAttributeValue> {
        logger.info("Fetching attributes for product {}", productId)
        return repository.findByProductId(productId)
    }

    fun getAttributesForProducts(productIds: List<UUID>): List<ProductAttributesResponse> {
        logger.info("Fetching attributes for multiple products: {}", productIds)

        if (productIds.isEmpty()) return emptyList()

        val productAttributes = repository.findByProductIds(productIds)
        if (productAttributes.isEmpty()) {
            return productIds.map { ProductAttributesResponse(it.toString(), emptyList()) }
        }

        val attributeIds = productAttributes.map { it.attributeId }.distinct()
        val attributeMap = attributeRepository.findByIdIn(attributeIds)
            .associateBy({ it.id }, { it.name })

        val grouped = productAttributes.groupBy { it.productId }

        return productIds.map { productId ->
            val specs = grouped[productId]?.map { pav ->
                ProductAttributesResponse.Specification(
                    name = attributeMap[pav.attributeId] ?: "",
                    value = pav.value
                )
            } ?: emptyList()

            ProductAttributesResponse(
                productId = productId.toString(),
                specifications = specs
            )
        }
    }


}
