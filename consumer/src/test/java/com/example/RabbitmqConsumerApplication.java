package com.example;

import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class RabbitmqConsumerApplication {

    @Value("${app.queue.name}")
    private String queueName;

    public static void main(String[] args) {
        SpringApplication.run(RabbitmqConsumerApplication.class, args);
    }

    @Bean
    public Queue demoQueue() {
        return new Queue(queueName, false);
    }

    @RabbitListener(queues = "#{demoQueue.name}")
    public void receiveMessage(String message) {
        System.out.println(">>> Received message: " + message);
    }
}
