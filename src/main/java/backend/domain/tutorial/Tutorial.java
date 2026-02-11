package backend.domain.tutorial;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class Tutorial {
    private String title;
    private String description;
    private String videoUrl;
    private Theme theme;
    private List<Material> materials;

    public Tutorial(String description, List<Material> materials, Theme theme, String title, String videoUrl) {
        this.description = description;
        this.materials = materials;
        this.theme = theme;
        this.title = title;
        this.videoUrl = videoUrl;
    }

    //default constructor

    public Tutorial() {
    }

    public List<Material> addMaterial(Material material) {
        this.materials.add(material);
        return materials;
    }

}
