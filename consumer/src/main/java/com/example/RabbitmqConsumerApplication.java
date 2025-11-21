package com.example;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class RabbitmqConsumerApplication {

    public static void main(String[] args) {
        SpringApplication.run(RabbitmqConsumerApplication.class, args);
        System.out.println(">>> Consumer Started");
    }

    @RabbitListener(queues = "demo.queue")
    public void receiveMessage(String message) {
        System.out.println("Received message: " + message);
    }
}
