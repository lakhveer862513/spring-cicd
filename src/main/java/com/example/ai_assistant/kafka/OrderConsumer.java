package com.example.ai_assistant.kafka;

import com.example.ai_assistant.models.Order;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class OrderConsumer {
    @KafkaListener(
           topics = "order-topic",
            groupId = "order-group"
    )
    public void consumeOrder(Order order){
        System.out.println("========== Order Received ==========");

        System.out.println("Order ID: " + order.getOrderId());
        System.out.println("Product Name: " + order.getProductName());
        System.out.println("Quantity: " + order.getQuantity());
        System.out.println("Price: " + order.getPrice());

        System.out.println("====================================");
    }
}
