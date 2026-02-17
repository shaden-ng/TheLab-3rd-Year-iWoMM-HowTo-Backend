package backend.persistence.tutorial;

import backend.domain.tutorial.Theme;
import backend.persistence.MaterialJpaEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "tutorials")
@NoArgsConstructor
@AllArgsConstructor
public class JpaTutorialEntity {
    @Id
    private UUID tutorialId;
    private String title;
    private String description;
    private String videoUrl;

    @Enumerated(value = EnumType.STRING)
    private Theme theme;

    @ElementCollection(fetch = FetchType.EAGER)
    private List<MaterialJpaEntity> materials;
}
