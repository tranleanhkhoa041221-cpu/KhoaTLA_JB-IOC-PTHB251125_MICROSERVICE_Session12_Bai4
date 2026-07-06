package ra.edu;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class PharmacyEvent {

    private String orderId;
    private String medicineId;
    private int quantity;
    private LocalDateTime createdAt = LocalDateTime.now();
}
