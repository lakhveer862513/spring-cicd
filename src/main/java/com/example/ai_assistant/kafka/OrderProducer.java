package com.example.ai_assistant.kafka;

import com.example.ai_assistant.models.Order;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderProducer {

    private static final String TOPIC = "order-topic";
    private final KafkaTemplate<String, Order> kafkaTemplate;

    public OrderProducer(KafkaTemplate<String, Order> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendOrder(Order order) {
        kafkaTemplate.send(
          TOPIC,
          order.getOrderId().toString(), order
        );
        System.out.println("Order sent to Kafka: " + order.getOrderId());
    }

}
