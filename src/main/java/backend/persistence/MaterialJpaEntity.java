package backend.persistence;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Table(name = "materials")
@NoArgsConstructor
@AllArgsConstructor
public class MaterialJpaEntity  {
    @Id
    private UUID materialId;
    private String item;
    private String url;
    private int amount;
}
