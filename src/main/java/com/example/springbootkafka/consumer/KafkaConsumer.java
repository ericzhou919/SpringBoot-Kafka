package com.example.springbootkafka.consumer;

import com.example.springbootkafka.model.TestMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumer {

    private static final Logger LOGGER = LoggerFactory.getLogger(KafkaConsumer.class);

    @KafkaListener(topics = "my_topic", groupId = "my_group_id")
    public void consume(TestMessage message) {
        LOGGER.info("Consumed Message in topic my_topic: " + message.toString());
    }
}
