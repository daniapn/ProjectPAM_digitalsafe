package com.kelompok.digitalsafe.data.repository

import com.kelompok.digitalsafe.data.model.Category
import com.kelompok.digitalsafe.data.model.ContentUpdate
import com.kelompok.digitalsafe.data.model.EducationalContent
import com.kelompok.digitalsafe.data.model.NewContent
import com.kelompok.digitalsafe.data.supabase
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Order
import io.github.jan.supabase.storage.storage
import io.ktor.http.ContentType
import java.util.UUID

class ContentRepository {

    suspend fun getCategories(): List<Category> =
        supabase.from("categories")
            .select { order("id", Order.ASCENDING) }
            .decodeList<Category>()

    suspend fun getContents(categoryId: Long? = null, limit: Long? = null): List<EducationalContent> =
        supabase.from("educational_contents")
            .select {
                filter { if (categoryId != null) eq("category_id", categoryId) }
                order("created_at", Order.DESCENDING)
                if (limit != null) limit(limit)
            }
            .decodeList<EducationalContent>()

    suspend fun getContent(id: String): EducationalContent =
        supabase.from("educational_contents")
            .select { filter { eq("id", id) } }
            .decodeSingle<EducationalContent>()

    suspend fun uploadImage(bytes: ByteArray): String {
        val bucket = supabase.storage.from("educational-images")
        val path = "contents/${UUID.randomUUID()}.jpg"
        bucket.upload(path, bytes) { contentType = ContentType.Image.JPEG }
        return bucket.publicUrl(path)
    }

    suspend fun deleteImageByUrl(url: String) {
        try {
            val path = url.substringAfter("/educational-images/")
            supabase.storage.from("educational-images").delete(path)
        } catch (e: Exception) {
        }
    }

    suspend fun addContent(newContent: NewContent) {
        supabase.from("educational_contents").insert(newContent)
    }

    suspend fun updateContent(id: String, data: ContentUpdate) {
        supabase.from("educational_contents").update(data) {
            filter { eq("id", id) }
        }
    }

    suspend fun deleteContent(content: EducationalContent) {
        supabase.from("educational_contents").delete {
            filter { eq("id", content.id) }
        }
        content.imageUrl?.takeIf { it.isNotBlank() }?.let { deleteImageByUrl(it) }
    }
}
