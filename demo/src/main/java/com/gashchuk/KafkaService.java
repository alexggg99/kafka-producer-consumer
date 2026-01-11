package com.gashchuk;

import com.gashchuk.domain.OrderEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class KafkaService {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public KafkaService(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public String placeOrder(String email) {
        String orderId = UUID.randomUUID().toString();
        OrderEvent event = new OrderEvent(orderId, email, LocalDateTime.now().plusDays(2));
        kafkaTemplate.send("test-topic", event);
        return orderId;
    }
}
