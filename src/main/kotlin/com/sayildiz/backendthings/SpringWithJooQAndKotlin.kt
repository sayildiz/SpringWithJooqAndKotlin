package com.sayildiz.springWithJooQAndKotlin

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.transaction.annotation.EnableTransactionManagement

@SpringBootApplication
@EnableTransactionManagement
class SpringWithJooQAndKotlinApplication

fun main(args: Array<String>) {
    runApplication<SpringWithJooQAndKotlinApplication>(*args)
}
