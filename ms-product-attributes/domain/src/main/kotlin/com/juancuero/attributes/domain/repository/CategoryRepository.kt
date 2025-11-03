package com.juancuero.attributes.domain.repository

import com.juancuero.attributes.domain.model.Category
import java.util.UUID

interface CategoryRepository {
    fun findAll(): List<Category>
    fun findById(id: UUID): Category?
    fun findByCode(code: String): Category?
    fun findByParentId(parentId: UUID?): List<Category>
    fun save(category: Category): Category
    fun delete(id: UUID)
}
