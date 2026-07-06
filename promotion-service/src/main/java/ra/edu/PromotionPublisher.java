package ra.edu;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

@Service
@RequiredArgsConstructor
@Slf4j
public class PromotionPublisher {

    private final RedisTemplate<String, Object> redisTemplate;
    private final ObjectMapper objectMapper;

    public void publishPromotionUpdate(Long productId) {
        try {
            String json = objectMapper.writeValueAsString(productId);
            redisTemplate.convertAndSend("promotion-updates", json);
            log.info("Promotion update sent for product {}", productId);
        } catch (Exception e) {
            log.error("Error publishing promotion update", e);
        }
    }
}
