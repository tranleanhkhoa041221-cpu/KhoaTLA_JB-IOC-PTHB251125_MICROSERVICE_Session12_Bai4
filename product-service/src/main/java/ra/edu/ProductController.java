package ra.edu;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PutMapping("/buy/{id}")
    public void buyProduct(@PathVariable Long id) {
        for (int i = 1; i <= 5; i++) { // giả lập 5 người cùng mua
            int userId = i;
            new Thread(() -> {
                String result = productService.buyProduct(id);
                System.out.println("Người dùng " + userId + " : " + result);
            }).start();
        }
    }

    @GetMapping("/{id}")
    public Product getProduct(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Long id, @RequestBody Product product) {
        product.setId(id);
        return productService.updateProduct(product);
    }
}
