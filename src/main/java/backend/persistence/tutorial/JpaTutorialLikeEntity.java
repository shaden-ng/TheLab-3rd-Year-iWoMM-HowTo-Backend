package backend.persistence.tutorial;

import backend.domain.tutorial.TutorialId;
import backend.domain.tutorial.TutorialLike;
import backend.domain.tutorial.TutorialLikeId;
import backend.domain.user.UserId;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Table(name = "tutorial_like", uniqueConstraints = @UniqueConstraint(columnNames = {"tutorialId", "userId"}))
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class JpaTutorialLikeEntity {
    @Id
    private UUID tutorialLikeId;
    private UUID tutorialId;
    private UUID userId;

    public static JpaTutorialLikeEntity fromDomain(TutorialLike tutorialLike) {
        return new JpaTutorialLikeEntity(
                tutorialLike.getTutorialId().id(),
                tutorialLike.getTutorialId().id(),
                tutorialLike.getUserId().id()
        );
    }
}
