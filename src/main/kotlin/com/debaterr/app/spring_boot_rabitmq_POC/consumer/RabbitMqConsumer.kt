package com.debaterr.app.spring_boot_rabitmq_POC.consumer

import com.debaterr.app.spring_boot_rabitmq_POC.models.Course
import com.debaterr.app.spring_boot_rabitmq_POC.publisher.RabbitMqProducer
import org.slf4j.LoggerFactory
import org.springframework.amqp.rabbit.annotation.RabbitListener
import org.springframework.stereotype.Service

@Service
class RabbitMqConsumer {
    companion object {
        private val log = LoggerFactory.getLogger(RabbitMqConsumer::class.java)
    }

    @RabbitListener(queues = [$$"${rabbitmq.queue.name}"])
    fun consume(message: Course) {
        log.info("Message received {}", message)
    }
}