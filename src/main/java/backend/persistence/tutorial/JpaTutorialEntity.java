package backend.persistence.tutorial;

import backend.domain.tutorial.Theme;
import backend.domain.tutorial.Tutorial;
import backend.domain.user.User;
import backend.persistence.JpaMaterialEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.jmolecules.ddd.annotation.AggregateRoot;

import java.util.List;
import java.util.UUID;

@Entity
@AggregateRoot
@Table(name = "tutorials")
@NoArgsConstructor
@Getter
public class JpaTutorialEntity {
    @Id
    private UUID tutorialId;
    private String title;
    private String description;
    private String videoUrl;
    @Enumerated(value = EnumType.STRING)
    private Theme theme;
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "tutorial_materials")
    private List<JpaMaterialEntity> materials;
    private String approvedBy;

    public JpaTutorialEntity(UUID tutorialId, String title, String description, String videoUrl, Theme theme, List<JpaMaterialEntity> materials, String approvedBy) {
        this.tutorialId = tutorialId;
        this.title = title;
        this.description = description;
        this.videoUrl = videoUrl;
        this.theme = theme;
        this.materials = materials;
        this.approvedBy = approvedBy;
    }

    public static JpaTutorialEntity fromDomain(Tutorial tutorial) {
        String approvedByUsername = null;
        if (tutorial.getApprovedBy() != null && tutorial.getApprovedBy().getOwner() instanceof User user) {
            approvedByUsername = user.getUsername();
        }

        return new JpaTutorialEntity(
                tutorial.getId().id(),
                tutorial.getTitle(),
                tutorial.getDescription(),
                tutorial.getVideoUrl(),
                tutorial.getTheme(),
                tutorial.getMaterials().stream()
                        .map(JpaMaterialEntity::fromDomain)
                        .toList(),
                approvedByUsername
        );
    }

//        public Tutorial toDomain() {
//            return new Tutorial(
//                    new TutorialId(tutorialId),
//                    title,
//                    description,
//                    videoUrl,
//                    theme,
//                    materials.stream().map(JpaMaterialEntity::toDomain).toList(),
//                    approvedBy
//            );
//        }
}
