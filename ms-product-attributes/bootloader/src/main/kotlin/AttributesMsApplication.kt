package com.juancuero.attributes

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories

@SpringBootApplication(scanBasePackages = ["com.juancuero.attributes"])
@EnableMongoRepositories(basePackages = ["com.juancuero.attributes.infrastructure.repository"])
class AlertMsApplication

fun main(args: Array<String>) {
    runApplication<AlertMsApplication>(*args)
}
