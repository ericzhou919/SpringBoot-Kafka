package com.example.springbootkafka.producer;

import com.example.springbootkafka.model.TestMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
public class KafkaProducer {

    private static final String TOPIC = "my_topic";
    private static final Logger LOGGER = LoggerFactory.getLogger(KafkaProducer.class);
    @Autowired
    private KafkaTemplate<String, TestMessage> kafkaTemplate;

    public void sendMessage(TestMessage message) {
        LOGGER.info(String.format("Producing message -> %s to topic: %s", message.toString(), TOPIC));
        CompletableFuture<SendResult<String, TestMessage>> future = kafkaTemplate.send(TOPIC, message);

        future.whenComplete((result, ex) -> {
            if (ex == null) {
                LOGGER.info("Sent message=[" + message.toString() +
                        "] with offset=[" + result.getRecordMetadata().offset() + "]");
            } else {
                LOGGER.error("Unable to send message=["
                        + message.toString() + "] due to : " + ex.getMessage());
            }
        });
    }
}
