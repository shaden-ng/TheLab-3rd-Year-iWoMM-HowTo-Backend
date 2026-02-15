package backend.domain.tutorial;

import backend.domain.user.Admin;
import lombok.AllArgsConstructor;
import lombok.Getter;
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
    private Admin approvedBy;

    public List<Material> addMaterial(Material material) {
        this.materials.add(material);
        return materials;
    }

    public boolean isApproved(){
        return this.approvedBy != null;
    }
}
