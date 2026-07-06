package ra.edu;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/promotions")
@RequiredArgsConstructor
public class PromotionController {

    private final PromotionPublisher publisher;

    @PostMapping("/update/{productId}")
    public String updatePromotion(@PathVariable Long productId) {
        publisher.publishPromotionUpdate(productId);
        return "✅ Promotion update published for product " + productId;
    }
}
