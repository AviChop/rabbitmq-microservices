package com.example;

import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class RabbitmqProducerApplication implements CommandLineRunner {

    @Value("${app.queue.name}")
    private String queueName;

    private final RabbitTemplate rabbitTemplate;

    public RabbitmqProducerApplication(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public static void main(String[] args) {
        SpringApplication.run(RabbitmqProducerApplication.class, args);
    }



    @Override
    public void run(String... args) throws Exception {
        String nameMessage = "Name: Aviral";   // put your name
        String ageMessage = "Age: 23";                // put your age

        System.out.println("Sending messages...");

        rabbitTemplate.convertAndSend(queueName, nameMessage);
        rabbitTemplate.convertAndSend(queueName, ageMessage);

        System.out.println("Messages sent!");
    }
}
