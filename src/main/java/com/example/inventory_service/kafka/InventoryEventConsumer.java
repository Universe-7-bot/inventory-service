package com.example.inventory_service.kafka;

import com.example.inventory_service.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class InventoryEventConsumer {

    private final InventoryService service;

    @KafkaListener(topics = "order-created")
    public void onOrderCreated(String orderId) {
        service.reserve(Long.parseLong(orderId));
    }

    @KafkaListener(topics = "payment-failed")
    public void onPaymentFailed(String orderId) {
        service.release(Long.parseLong(orderId));
    }
}
