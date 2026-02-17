package backend.domain.tutorial;

import backend.domain.user.roles.Admin;
import jakarta.persistence.ElementCollection;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.jmolecules.ddd.annotation.AggregateRoot;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@AggregateRoot
public class Tutorial {
    private TutorialId id;
    private String title;
    private String description;
    private String videoUrl;
    private Theme theme;
    @ElementCollection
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
