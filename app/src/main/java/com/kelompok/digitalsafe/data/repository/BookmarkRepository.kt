package com.kelompok.digitalsafe.data.repository

import com.kelompok.digitalsafe.data.model.BookmarkRef
import com.kelompok.digitalsafe.data.model.BookmarkWithContent
import com.kelompok.digitalsafe.data.model.NewBookmark
import com.kelompok.digitalsafe.data.supabase
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Columns
import io.github.jan.supabase.postgrest.query.Order

class BookmarkRepository {

    private fun uid(): String =
        supabase.auth.currentUserOrNull()?.id ?: error("Belum login")

    suspend fun getBookmarks(): List<BookmarkWithContent> =
        supabase.from("bookmarks")
            .select(Columns.raw("id, content_id, educational_contents(*)")) {
                filter { eq("user_id", uid()) }
                order("created_at", Order.DESCENDING)
            }
            .decodeList<BookmarkWithContent>()

    suspend fun isBookmarked(contentId: String): Boolean =
        supabase.from("bookmarks")
            .select(Columns.raw("id")) {
                filter {
                    eq("user_id", uid())
                    eq("content_id", contentId)
                }
            }
            .decodeList<BookmarkRef>()
            .isNotEmpty()

    suspend fun add(contentId: String) {
        supabase.from("bookmarks").insert(NewBookmark(contentId = contentId))
    }

    suspend fun removeByContent(contentId: String) {
        supabase.from("bookmarks").delete {
            filter {
                eq("user_id", uid())
                eq("content_id", contentId)
            }
        }
    }

    suspend fun remove(bookmarkId: String) {
        supabase.from("bookmarks").delete {
            filter { eq("id", bookmarkId) }
        }
    }
}