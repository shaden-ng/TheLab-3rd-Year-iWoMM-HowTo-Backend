package backend.persistence;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import javax.annotation.processing.Generated;
import java.util.UUID;

@Entity
@Table
public class MaterialJpaEntity  {
    @Id
    private UUID materialId;
    private String item;
    private String url;
    private int amount;

    public MaterialJpaEntity() {}

    public MaterialJpaEntity(UUID materialId, String item, String url, int amount) {}
}
