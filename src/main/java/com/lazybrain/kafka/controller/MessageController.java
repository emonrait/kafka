package com.lazybrain.kafka.controller;


import com.lazybrain.kafka.models.KafkaMessageRequest;
import com.lazybrain.kafka.service.MessageProducerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping(path = "/api/v1/", produces = {"application/json"})
public class MessageController {

    private final MessageProducerService messageProducerService;

    @PostMapping(path = "/send/message")
    public String sendMessage(@RequestBody KafkaMessageRequest request) {
        messageProducerService.sendMessage("my-topic", request.getMessage());
        return "Success";
    }

}
