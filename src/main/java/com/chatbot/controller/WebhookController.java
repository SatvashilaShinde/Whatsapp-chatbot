package com.chatbot.controller;

import com.chatbot.model.MessageRequest;
import com.chatbot.service.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/webhook")
public class WebhookController {

    @Autowired
    private ChatService chatService;

    // POST API (for Postman)
    @PostMapping
    public String receiveMessage(@RequestBody MessageRequest request) {

        System.out.println("Received message: " + request.getMessage());

        String reply = chatService.getReply(request.getMessage());

        return reply;
    }

    // GET API (for Browser)
    @GetMapping
    public String testMessage(@RequestParam String message) {
        System.out.println("Received message: " + message);
        return chatService.getReply(message);
    }
}