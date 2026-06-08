package com.fintech.cuenta_service.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMqConfig {
    public static final String CLIENT_EXCHANGE = "client.exchange";
    public static final String CLIENT_QUEUE = "client.sync.queue";
    public static final String CLIENT_ROUTING_KEY = "client.sync";

    public static final String CLIENT_DLX = "client.dlx";
    public static final String CLIENT_DLQ = "client.sync.queue.dlq";

    @Bean DirectExchange clientExchange() { return new DirectExchange(CLIENT_EXCHANGE, true, false); }

    @Bean
    Queue clientQueue() {
        return QueueBuilder.durable(CLIENT_QUEUE)
                .withArgument("x-dead-letter-exchange", CLIENT_DLX)
                .withArgument("x-dead-letter-routing-key", CLIENT_ROUTING_KEY)
                .build();
    }

    @Bean Jackson2JsonMessageConverter jackson2JsonMessageConverter() { return new Jackson2JsonMessageConverter(); }

    @Bean Binding clientBinding(Queue clientQueue, DirectExchange clientExchange) {
        return BindingBuilder.bind(clientQueue).to(clientExchange).with(CLIENT_ROUTING_KEY);
    }

    @Bean DirectExchange clientDeadLetterExchange() { return new DirectExchange(CLIENT_DLX, true, false); }

    @Bean Queue clientDeadLetterQueue() { return QueueBuilder.durable(CLIENT_DLQ).build(); }

    @Bean
    Binding clientDeadLetterBinding(Queue clientDeadLetterQueue, DirectExchange clientDeadLetterExchange) {
        return BindingBuilder.bind(clientDeadLetterQueue).to(clientDeadLetterExchange).with(CLIENT_ROUTING_KEY);
    }
}
