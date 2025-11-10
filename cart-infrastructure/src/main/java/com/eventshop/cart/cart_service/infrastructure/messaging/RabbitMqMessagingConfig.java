package com.eventshop.cart.cart_service.infrastructure.messaging;

import com.eventshop.messaging.core.abstractions.CommandDispatcher;
import com.eventshop.messaging.core.abstractions.EventBus;
import com.eventshop.messaging.rabbitmq.bus.RabbitMqEventBus;
import com.eventshop.messaging.rabbitmq.bus.RabbitMqOptions;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class RabbitMqMessagingConfig {

    @Bean
    public RabbitMqOptions cartRabbitMqOptions(
            @Value("${eventshop.messaging.cart.rabbit.uri}") String uri,
            @Value("${eventshop.messaging.cart.rabbit.exchange}") String exchange,
            @Value("${eventshop.messaging.cart.rabbit.queue-prefix}") String queuePrefix
    ) {
        return RabbitMqOptions.topicDefaults(uri, exchange, queuePrefix);
    }

    @Bean
    public RabbitMqEventBus cartRabbitMqEventBus(
            @Qualifier("cartRabbitMqOptions") RabbitMqOptions options
    ) {
        CommandDispatcher dispatcher = null;
        return new RabbitMqEventBus(options, dispatcher);
    }

    @Bean
    @Primary
    public EventBus eventBus(
            @Qualifier("cartRabbitMqEventBus") RabbitMqEventBus cartRabbitMqEventBus
    ) {
        return cartRabbitMqEventBus;
    }
}
