package com.sayildiz.springWithJooQAndKotlin

import com.sayildiz.springWithJooQAndKotlin.jooq.generated.tables.Author
import org.jooq.DSLContext
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

data class AuthorDTO(
    val id: Int,
    val firstName: String,
    val lastName: String
)
@RestController
@RequestMapping("/api")
class HelloController(
   val dsl: DSLContext
) {
    val author = Author.AUTHOR

    @GetMapping("/hello")
    fun hello(): String{
        val authorRecord =  dsl
            .select(author.ID, author.FIRST_NAME, author.LAST_NAME)
            .from(author)
            .fetch()
            .into(AuthorDTO::class.java)
        return authorRecord.toString()
    }
}