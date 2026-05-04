package com.kafka.example.pub.service;

import lombok.RequiredArgsConstructor;
import org.apache.kafka.clients.consumer.KafkaConsumer;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.messaging.support.GenericMessage;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PubService {

    private final KafkaTemplate<String, String> producerTemplate;

    public void sendText(String text) {
        System.out.println(text);
        producerTemplate.send(new GenericMessage<>(text));
    }
}
