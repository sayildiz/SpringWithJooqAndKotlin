package com.sayildiz.springWithJooQAndKotlin

import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.server.ResponseStatusException

@RestController
@RequestMapping("/api/books")
class BookController(private val bookService: BookService) {

    @GetMapping("/{id}")
    fun getBook(@PathVariable id: Int): BookDTO{
        return bookService.getBookById(id)
            ?: throw ResponseStatusException(HttpStatus.NOT_FOUND,
                "Book not found with ID: $id")
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun createBook(@RequestBody bookDTO: BookDTO): BookDTO{
        return bookService.createBook(bookDTO)
    }
}