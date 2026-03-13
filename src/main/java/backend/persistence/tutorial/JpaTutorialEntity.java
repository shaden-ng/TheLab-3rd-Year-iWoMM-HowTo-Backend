package backend.persistence.tutorial;

import backend.domain.tutorial.Theme;
import backend.domain.tutorial.Tutorial;
import backend.domain.user.User;
import backend.persistence.video.JpaVideoEmbeddable;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.jmolecules.ddd.annotation.AggregateRoot;

import java.util.List;
import java.util.UUID;

@Entity
@AggregateRoot
@Table(name = "tutorials")
@NoArgsConstructor
@AllArgsConstructor
@Getter
public class JpaTutorialEntity {
    @Id
    private UUID tutorialId;
    private UUID creatorId;
    private String title;
    private String description;
    @Embedded
    private JpaVideoEmbeddable video;
    @Enumerated(value = EnumType.STRING)
    private Theme theme;
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "tutorial_materials", joinColumns = @JoinColumn(name = "tutorial_id"))
    private List<JpaMaterialEntity> materials;
    private String approvedBy;

    public static JpaTutorialEntity fromDomain(Tutorial tutorial) {
        String approvedByUsername = null;
        if (tutorial.getApprovedBy() != null && tutorial.getApprovedBy().getOwner() instanceof User user) {
            approvedByUsername = user.getUsername();
        }

        return new JpaTutorialEntity(
                tutorial.getId().id(),
                tutorial.getCreatorId().id(),
                tutorial.getTitle(),
                tutorial.getDescription(),
                JpaVideoEmbeddable.fromDomain(tutorial.getVideo()),
                tutorial.getTheme(),
                tutorial.getMaterials().stream()
                        .map(JpaMaterialEntity::fromDomain)
                        .toList(),
                approvedByUsername
        );
    }
}
