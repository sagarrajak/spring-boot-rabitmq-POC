package com.debaterr.app.spring_boot_rabitmq_POC.publisher

import com.debaterr.app.spring_boot_rabitmq_POC.dto.Course
import lombok.extern.java.Log
import lombok.extern.slf4j.Slf4j
import org.slf4j.LoggerFactory
import org.springframework.amqp.rabbit.core.RabbitTemplate
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Service

@Service
@Slf4j
class RabbitMqProducer(
    private val rabbitTemplate: RabbitTemplate
) {
    companion object {
        private val log = LoggerFactory.getLogger(RabbitMqProducer::class.java)
    }
    @Value($$"${rabbitmq.exchange.name}")
    lateinit var exchangeName: String;

    @Value($$"${rabbitmq.routingkey.name}")
    lateinit var routingKey: String;

    fun sendMessage(meesage: String) {
        log.info("Message send -> {}", meesage)
        rabbitTemplate.convertAndSend(exchangeName, routingKey, meesage);
    }

    fun sendCourse(message: com.debaterr.app.spring_boot_rabitmq_POC.models.Course) {
        rabbitTemplate.convertAndSend(exchangeName, routingKey, message);
    }
}