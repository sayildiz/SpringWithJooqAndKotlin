package com.sayildiz.springWithJooQAndKotlin

import com.sayildiz.springWithJooQAndKotlin.jooq.generated.tables.Book.BOOK
import com.sayildiz.springWithJooQAndKotlin.jooq.generated.tables.records.BookRecord
import org.jooq.DSLContext
import org.springframework.stereotype.Repository


@Repository
class BookRepository(
    private val dslContext: DSLContext
) {

    fun findById(id: Int): BookRecord? {
        return dslContext.selectFrom(BOOK)
            .where(BOOK.ID.eq(id))
            .fetchOne()
    }

    fun insert(book: BookRecord): Int {
        val result = dslContext.insertInto(BOOK)
            .set(book)
            .returningResult(BOOK.ID)
            .fetchOne()

        return result?.get(BOOK.ID) ?: throw IllegalStateException("Failed to insert book and retrieve ID.")
    }

}