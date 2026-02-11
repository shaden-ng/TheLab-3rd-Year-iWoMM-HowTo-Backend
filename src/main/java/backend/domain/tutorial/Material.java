package backend.domain.tutorial;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Material {
    private String item;
    private String url;
    private int amount;
    MaterialId materialId;

    public Material(String url, String item, int amount) {
        this.url = url;
        this.item = item;
        this.amount = amount;
    }

    //def constructer

    public Material() {
    }
}
