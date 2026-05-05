package com.kafka.example.pub.service;

import com.kafka.example.pub.infra.model.JsonMessage;
import lombok.RequiredArgsConstructor;
import org.apache.kafka.clients.consumer.KafkaConsumer;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.messaging.support.GenericMessage;
import org.springframework.stereotype.Service;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.exc.JsonNodeException;

@Service
@RequiredArgsConstructor
public class PubService {

    private final KafkaTemplate<String, String> producerTemplate;
    private final ObjectMapper objectMapper;
    String defaultTopic = "MY.TEST.TOPIC.1";

    public void sendText(String text) {
        System.out.println(text);

        // obj json
        producerTemplate.send(new GenericMessage<>(text));

    }

    public void sendJson(String eventMessage) {
        try {
            JsonMessage jsonMessage = objectMapper.readValue(eventMessage, JsonMessage.class);

            String json = objectMapper.writeValueAsString(jsonMessage);

            producerTemplate.send(defaultTopic, json);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


}
