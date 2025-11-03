package com.juancuero.attributes.infrastructure.repository

import com.juancuero.attributes.infrastructure.document.AttributeDocument
import org.springframework.data.mongodb.repository.MongoRepository
import org.springframework.stereotype.Repository
import java.util.*

@Repository
interface SpringAttributeMongoRepository : MongoRepository<AttributeDocument, UUID> {

    fun findByCode(code: String): AttributeDocument?
    fun findByIdIn(ids: List<UUID>): List<AttributeDocument>
}
