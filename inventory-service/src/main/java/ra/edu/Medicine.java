package ra.edu;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Medicine {
    @Id
    private String id;
    private String name;
    private int stock;
}
