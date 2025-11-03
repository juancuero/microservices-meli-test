package com.juancuero.attributes.infrastructure.repository

import com.juancuero.attributes.infrastructure.document.CategoryDocument
import org.springframework.data.mongodb.repository.MongoRepository
import org.springframework.stereotype.Repository
import java.util.*

@Repository
interface SpringCategoryMongoRepository : MongoRepository<CategoryDocument, UUID> {

    fun findByCode(code: String): CategoryDocument?

    fun findByParentId(parentId: UUID?): List<CategoryDocument>
}
