package com.example.inventory_service.service;

import com.example.inventory_service.kafka.InventoryEventProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InventoryService {

    private final InventoryEventProducer producer;

    public void reserve(Long orderId) {
        if (orderId % 2 == 0) {
            producer.publishInventoryFailed(orderId);
            return;
        }
        producer.publishInventoryReserved(orderId);
    }

    public void release(Long orderId) {
        producer.publishInventoryReleased(orderId);
    }
}
