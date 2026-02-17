package backend.domain.tutorial;

import lombok.Getter;
import lombok.Setter;
import org.jmolecules.ddd.annotation.ValueObject;

@ValueObject
@Getter
@Setter
public class Material {
    private String item;
    private String url;
    private double amount;

    public Material(String url, String item, double amount) {
        this.url = url;
        this.item = item;
        this.amount = amount;
    }
}
