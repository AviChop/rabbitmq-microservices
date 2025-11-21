package com.example.producer;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProducerController {

    private final RabbitTemplate rabbitTemplate;

    public ProducerController(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @GetMapping("/send")
    public String sendMessage(
            @RequestParam String name,
            @RequestParam String age) {

        rabbitTemplate.convertAndSend("demo.queue", name);
        rabbitTemplate.convertAndSend("demo.queue", age);

        return "Messages sent: " + name + ", " + age;
    }
}
