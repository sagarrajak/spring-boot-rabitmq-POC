package com.debaterr.app.spring_boot_rabitmq_POC.config



import org.springframework.amqp.core.Binding
import org.springframework.amqp.core.BindingBuilder
import org.springframework.amqp.core.Queue
import org.springframework.amqp.core.TopicExchange
import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class RabbitmqConfig {
     @Value($$"${rabbitmq.queue.name}")
     lateinit var queueName: String;

    @Value($$"${rabbitmq.exchange.name}")
    lateinit var exchangeName: String;

    @Value($$"${rabbitmq.routingkey.name}")
    lateinit var routingKey: String;

    @Bean fun getQueue(): Queue = Queue(queueName);

    @Bean
    fun getTopicExchange() = TopicExchange(exchangeName)

    //binding between queue and exchange
    @Bean
    fun getBinding(): Binding {
        return BindingBuilder
                .bind(getQueue())
                .to(getTopicExchange())
                .with(routingKey);
    }

    //ConnectionFactory
    //RabbitTemplate
    //RabbitAdmin
}