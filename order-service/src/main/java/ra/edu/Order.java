package ra.edu;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Order {

    @Id
    private Long id;
    private String customerName;
    private String productId;
    private int quantity;
}
