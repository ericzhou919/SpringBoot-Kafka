package com.example.springbootkafka.controller;

import com.example.springbootkafka.model.TestMessage;
import com.example.springbootkafka.producer.KafkaProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/kafka")
public class MessageController {

    @Autowired
    private KafkaProducer producer;

    @PostMapping("/send")
    public String sendMessageToKafkaTopic(@RequestBody TestMessage message) {
        producer.sendMessage(message);
        return "Message sent to Kafka topic successfully!";
    }
}
