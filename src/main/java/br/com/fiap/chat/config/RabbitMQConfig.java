package br.com.fiap.chat.config;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.amqp.rabbit.annotation.EnableRabbit;

@Configuration
@EnableRabbit
public class RabbitMQConfig {

    public static final String CHAT_QUEUE = "chat-queue";

    @Bean
    public Queue chatQueue() {
        // durable=true para manter a fila após restart do broker
        return new Queue(CHAT_QUEUE, true);
    }
}
