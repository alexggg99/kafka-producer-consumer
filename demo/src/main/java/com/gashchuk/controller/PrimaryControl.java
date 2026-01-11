package com.gashchuk.controller;

import com.gashchuk.KafkaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PrimaryControl {

    @Autowired
    private KafkaService kafkaService;

    @PostMapping("/initMessage")
    public ResponseEntity<String> initMessage() {
        kafkaService.placeOrder("allex@mail.com");
        return ResponseEntity.ok("test");
    }

}
