package ra.edu;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

@Service
@RequiredArgsConstructor
@Slf4j
public class InventoryConsumer {

    private final ObjectMapper objectMapper;
    private final MedicineRepository medicineRepository;

//    @KafkaListener(topics = "medicine-stock-events", groupId = "inventory-group")
//    public void consumeOrderEvent(String message) {
//        // Parse JSON string -> OrderEvent object
//        PharmacyEvent event = objectMapper.readValue(message, PharmacyEvent.class);
//
//        log.info("Received OrderEvent: {}", event);
//
//        // Update stock in DB
//        medicineRepository.updateStock(event.getMedicineId(), event.getQuantity());
//
//        log.info("✅ Updated stock for medicineId {} by -{}", event.getMedicineId(), event.getQuantity());
//    }
    @KafkaListener(topics = "order-events", groupId = "inventory-group")
    public void consumeOrderEvent(String message) {
        try {
            OrderCreatedEvent event = objectMapper.readValue(message, OrderCreatedEvent.class);
            log.info("Inventory received order: {}", event);

            medicineRepository.updateStock(event.getProductId(), event.getQuantity());
            log.info("Stock updated for product {}", event.getProductId());
        } catch (Exception e) {
            log.error("Error processing order event", e);
        }
    }
    }
