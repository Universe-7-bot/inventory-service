package com.example.inventory_service.kafka;

import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class InventoryEventProducer {
    private final KafkaTemplate<String, Long> kafkaTemplate;

    private static final String INVENTORY_RESERVED = "inventory-reserved";
    private static final String INVENTORY_FAILED = "inventory-failed";
    private static final String INVENTORY_RELEASED = "inventory-released";

    public void publishInventoryReserved(Long orderId) {
        kafkaTemplate.send(INVENTORY_RESERVED, orderId.toString(), orderId);
    }

    public void publishInventoryFailed(Long orderId) {
        kafkaTemplate.send(INVENTORY_FAILED, orderId.toString(), orderId);
    }

    public void publishInventoryReleased(Long orderId) {
        kafkaTemplate.send(INVENTORY_RELEASED, orderId.toString(), orderId);
    }
}
