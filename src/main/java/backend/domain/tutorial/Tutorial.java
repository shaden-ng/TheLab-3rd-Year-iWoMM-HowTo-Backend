package backend.domain.tutorial;

import backend.domain.user.UserId;
import backend.domain.user.roles.Admin;
import backend.domain.video.Video;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class Tutorial {
    private TutorialId id;
    private UserId creatorId;
    private String title;
    @Column(length = 500)
    private String description;
    private Video video;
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
