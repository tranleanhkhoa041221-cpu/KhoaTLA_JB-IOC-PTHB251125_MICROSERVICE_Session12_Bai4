package ra.edu;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmailConsumer {
    private final ObjectMapper objectMapper;

    @KafkaListener(topics = "order-events", groupId = "email-group")
    public void consumeOrderEvent(String message) {
        try {
            OrderCreatedEvent event = objectMapper.readValue(message, OrderCreatedEvent.class);
            log.info("Sending email to customer {} for order {}", event.getCustomerName(), event.getOrderId());
        } catch (Exception e) {
            log.error("Error sending email", e);
        }
    }
}
