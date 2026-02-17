package backend.persistence;

import jakarta.persistence.Embeddable;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.jmolecules.ddd.annotation.ValueObject;

@ValueObject
@Table(name = "materials")
@Embeddable
public class MaterialJpaEntity  {
    private String item;
    private String url;
    private double amount;
}
