package backend.persistence;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.jmolecules.ddd.annotation.ValueObject;

@ValueObject
@Table(name = "materials")
@NoArgsConstructor
@AllArgsConstructor
public class MaterialJpaEntity  {
    private String item;
    private String url;
    private double amount;
}
