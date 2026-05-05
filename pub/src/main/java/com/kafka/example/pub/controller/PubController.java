package com.kafka.example.pub.controller;

import com.kafka.example.pub.service.PubService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/publish")
@RequiredArgsConstructor
public class PubController {

    private final PubService pubService;

    @PostMapping("/send")
    public void sendText(@RequestBody String text) {
        System.out.println("Request " + text);
        pubService.sendText(text);
    }

    @PostMapping("/send-json")
    public void sendJsn(@RequestBody String text) {
        System.out.println("Request " + text);
        pubService.sendJson(text);
    }
}
