package ra.edu;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.CacheManager;
import org.springframework.data.redis.connection.Message;
import org.springframework.data.redis.connection.MessageListener;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;


@Service
@RequiredArgsConstructor
@Slf4j
public class PromotionSubscriber implements MessageListener {

    private final ObjectMapper objectMapper;
    private final CacheManager cacheManager;

    @Override
    public void onMessage(Message message, byte[] pattern) {
        try {
            String json = new String(message.getBody());
            Long productId = objectMapper.readValue(json, Long.class);

            // Xóa cache sản phẩm để buộc lấy giá mới từ DB
            var cache = cacheManager.getCache("products");
            if (cache != null) {
                cache.evict(productId);
            }

            log.info("Promotion update received. Cache for product {} cleared!", productId);
        } catch (Exception e) {
            log.error("Error processing promotion update", e);
        }
    }
}