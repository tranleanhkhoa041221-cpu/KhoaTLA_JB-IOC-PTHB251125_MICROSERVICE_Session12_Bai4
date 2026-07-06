package ra.edu;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductService {

    private final ProductRepository productRepository;
    private final RedissonClient redissonClient;

    public String buyProduct(Long id) {
        String lockKey = "lock:product:" + id;
        RLock lock = redissonClient.getLock(lockKey);

        boolean isLocked = false;
        try {
            // Thử lấy lock trong 3 giây, giữ lock 5 giây
            isLocked = lock.tryLock(3, 5, TimeUnit.SECONDS);
            if (isLocked) {
                Product product = productRepository.findById(id)
                        .orElseThrow(() -> new RuntimeException("Không tìm thấy sản phẩm!"));

                if (product.getStock() > 0) {
                    product.setStock(product.getStock() - 1);
                    productRepository.save(product);
                    log.info("Mua thành công sản phẩm: {}", product.getName());
                    return "Mua thành công sản phẩm: " + product.getName();
                } else {
                    log.info("Sản phẩm đã hết hàng!");
                    return "Sản phẩm đã hết hàng!";
                }
            } else {
                return "Không thể lấy lock, vui lòng thử lại!";
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return "Lỗi khi lấy lock!";
        } finally {
            if (isLocked) {
                lock.unlock();
            }
        }
    }

    @Cacheable(value = "products", key = "#id")
    public Product getProductById(Long id) {
        System.out.println("🔍 Querying database for productId: " + id);
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    @CacheEvict(value = "products", key = "#product.id")
    public Product updateProduct(Product product) {
        System.out.println("💾 Updating product info for ID: " + product.getId());
        return productRepository.save(product);
    }
}
