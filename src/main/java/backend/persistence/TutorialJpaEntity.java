package backend.persistence;

import backend.domain.tutorial.Material;
import backend.domain.tutorial.Theme;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.List;
import java.util.UUID;

@Entity
@Table
public class TutorialJpaEntity {
    @Id
    private UUID tutorialId;
    private String title;
    private String description;
    private String videoUrl;
    private Theme theme;
    private List<Material> materials;

    public TutorialJpaEntity() {
    }

    public TutorialJpaEntity(String description, List<Material> materials, Theme theme, String title, UUID tutorialId, String videoUrl) {
        this.description = description;
        this.materials = materials;
        this.theme = theme;
        this.title = title;
        this.tutorialId = tutorialId;
        this.videoUrl = videoUrl;
    }
}
