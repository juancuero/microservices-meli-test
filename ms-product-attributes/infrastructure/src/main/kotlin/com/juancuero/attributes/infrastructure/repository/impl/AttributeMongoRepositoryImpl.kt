package com.juancuero.attributes.infrastructure.repository.impl

import com.juancuero.attributes.domain.model.Attribute
import com.juancuero.attributes.domain.repository.AttributeRepository
import com.juancuero.attributes.infrastructure.document.AttributeDocument
import com.juancuero.attributes.infrastructure.repository.SpringAttributeMongoRepository
import org.springframework.stereotype.Repository
import java.util.*

@Repository
class AttributeMongoRepositoryImpl(
    private val mongoRepo: SpringAttributeMongoRepository
) : AttributeRepository {

    override fun findAll(): List<Attribute> = mongoRepo.findAll().map { it.toDomain() }

    override fun findById(id: UUID): Attribute? =
        mongoRepo.findById(id).orElse(null)?.toDomain()

    override fun findByCode(code: String): Attribute? =
        mongoRepo.findByCode(code)?.toDomain()

    override fun save(attribute: Attribute): Attribute =
        mongoRepo.save(AttributeDocument.from(attribute)).toDomain()

    override fun delete(id: UUID) = mongoRepo.deleteById(id)

    override fun findByIdIn(ids: List<UUID>) = mongoRepo.findByIdIn(ids).map { it.toDomain() }
}
