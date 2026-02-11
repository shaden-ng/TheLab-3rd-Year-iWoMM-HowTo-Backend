package backend.domain.tutorial;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class Tutorial {
    private String title;
    private String description;
    private String videoUrl;
    private Theme theme;
    private List<Material> materials;

    public List<Material> addMaterial(Material material) {
        this.materials.add(material);
        return materials;
    }

}
