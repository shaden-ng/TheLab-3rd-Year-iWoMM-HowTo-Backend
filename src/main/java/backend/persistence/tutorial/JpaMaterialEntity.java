package backend.persistence.tutorial;

import backend.domain.tutorial.Material;
import jakarta.persistence.Embeddable;
import org.jmolecules.ddd.annotation.ValueObject;

@ValueObject
@Embeddable
public class JpaMaterialEntity {
    private String item;
    private String url;
    private double amount;

    public JpaMaterialEntity() {}

    public JpaMaterialEntity(String item, String url, double amount) {
        this.item = item;
        this.url = url;
        this.amount = amount;
    }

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
