package com.gashchuk.listener;

import com.gashchuk.domain.OrderEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;


@Service
public class KafkaListenerService {

    private static final Logger logger = LoggerFactory.getLogger("KafkaListenerService.class");

    @KafkaListener(topics = "test-topic", groupId = "kafkaConsumer")
    public void sendNotificationIfReserved(OrderEvent payload) {
        logger.info("Logger 1 [JSON] received Payload: {} ", payload.toString());
    }

}
