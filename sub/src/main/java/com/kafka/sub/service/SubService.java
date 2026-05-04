package com.kafka.sub.service;

import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SubService {

    @KafkaListener(topics = "MY.TEST.TOPIC.1", groupId = "my-groupId")
    public void consume(String eventMessage) {
        System.out.println("message received" + eventMessage);
    }
}
