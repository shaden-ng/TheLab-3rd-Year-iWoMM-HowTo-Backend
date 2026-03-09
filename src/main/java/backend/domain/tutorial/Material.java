package backend.domain.tutorial;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Material {
    private String item;
    private String url;
    private double amount;
}
