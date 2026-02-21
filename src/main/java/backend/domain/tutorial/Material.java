package backend.domain.tutorial;

import lombok.Getter;
import lombok.Setter;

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
