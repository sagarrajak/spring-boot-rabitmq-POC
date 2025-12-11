package com.debaterr.app.spring_boot_rabitmq_POC.controller

import com.debaterr.app.spring_boot_rabitmq_POC.publisher.RabbitMqProducer
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1")
class MessageController(
private val producer: RabbitMqProducer
) {
    @GetMapping("/publish")
    public fun sendMessage(@RequestParam("message") message: String): ResponseEntity<String> {
        return try {
            producer.sendMessage(message)
            ResponseEntity.ok("Send")
        } catch (e: Exception) {
            ResponseEntity.status(HttpStatus.BAD_REQUEST).body("something went wrong!");
        }
    }
}