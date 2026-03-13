package backend.persistence.tutorial;

import backend.domain.tutorial.Material;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.jmolecules.ddd.annotation.ValueObject;

@ValueObject
@Embeddable
@AllArgsConstructor
@NoArgsConstructor
public class JpaMaterialEntity {
    private String item;
    private String url;
    private double amount;

    // Convert domain object → JPA entity
    public static JpaMaterialEntity fromDomain(Material material) {
        return new JpaMaterialEntity(
                material.getItem(),
                material.getUrl(),
                material.getAmount()
        );
    }

    public Material toDomain() {
        return new Material(
                item,
                url,
                amount
        );
    }
}
