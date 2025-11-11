package com.sayildiz.springWithJooQAndKotlin

import com.sayildiz.springWithJooQAndKotlin.jooq.generated.tables.records.BookRecord
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class BookService(
    private val bookRepository: BookRepository
) {

    @Transactional(readOnly = true)
    fun getBookById(id: Int): BookDTO?{
        val record = bookRepository.findById(id) ?: return null

        return BookDTO(
            id = record.id,
            title = record.title,
        )
    }

    @Transactional
    fun createBook(bookDTO: BookDTO): BookDTO{
        require(bookDTO.title.isNotBlank()){ "Book title cannot be empty."}

        val record = BookRecord()
        record.title = bookDTO.title

        val generatedId = bookRepository.insert(record)

        return bookDTO.copy(id = generatedId)

    }
}