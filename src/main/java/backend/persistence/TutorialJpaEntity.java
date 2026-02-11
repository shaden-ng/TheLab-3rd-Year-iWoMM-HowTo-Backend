package backend.persistence;

import backend.domain.tutorial.Theme;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "tutorials")
@NoArgsConstructor
@AllArgsConstructor
public class TutorialJpaEntity {
    @Id
    private UUID tutorialId;
    private String title;
    private String description;
    private String videoUrl;

    @Enumerated(value = EnumType.STRING)
    private Theme theme;

    @OneToMany
    private List<MaterialJpaEntity> materials;
}
