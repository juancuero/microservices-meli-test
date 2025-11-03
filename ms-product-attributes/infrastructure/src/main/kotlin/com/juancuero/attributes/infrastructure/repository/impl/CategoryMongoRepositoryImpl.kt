package com.juancuero.attributes.infrastructure.repository.impl

import com.juancuero.attributes.domain.model.Category
import com.juancuero.attributes.domain.repository.CategoryRepository
import com.juancuero.attributes.infrastructure.document.CategoryDocument
import com.juancuero.attributes.infrastructure.repository.SpringCategoryMongoRepository
import org.springframework.stereotype.Repository
import java.util.*

@Repository
class CategoryMongoRepositoryImpl(
    private val mongoRepo: SpringCategoryMongoRepository
) : CategoryRepository {

    override fun findAll(): List<Category> = mongoRepo.findAll().map { it.toDomain() }

    override fun findById(id: UUID): Category? =
        mongoRepo.findById(id).orElse(null)?.toDomain()

    override fun findByCode(code: String): Category? =
        mongoRepo.findByCode(code)?.toDomain()

    override fun findByParentId(parentId: UUID?): List<Category> =
        mongoRepo.findByParentId(parentId).map { it.toDomain() }

    override fun save(category: Category): Category =
        mongoRepo.save(CategoryDocument.from(category)).toDomain()

    override fun delete(id: UUID) = mongoRepo.deleteById(id)
}
