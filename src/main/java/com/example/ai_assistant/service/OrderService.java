package com.example.ai_assistant.service;

import com.example.ai_assistant.kafka.OrderProducer;
import com.example.ai_assistant.models.Order;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final OrderProducer orderProducer;

    public OrderService(OrderProducer orderProducer) {
        this.orderProducer = orderProducer;
    }

    public String CreateOrder(Order order){
        orderProducer.sendOrder(order);
        return "Order sent successfully to Kafka";
    }
}
