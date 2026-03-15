package backend.persistence.tutorial;

import backend.domain.tutorial.Engagement;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Table(name = "engagements", uniqueConstraints = @UniqueConstraint(columnNames = {"tutorialId", "userId", "playbackId"}))
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class JpaEngagementEntity {
    @Id
    private UUID tutorialLikeId;
    private UUID tutorialId;
    private UUID userId;
    private UUID playbackId;

    public static JpaEngagementEntity fromDomain(Engagement engagement) {
        UUID playbackId = engagement.getPlaybackId() != null
                ? engagement.getPlaybackId().id()
                : null;

        return new JpaEngagementEntity(
                engagement.getId().id(),
                engagement.getTutorialId().id(),
                engagement.getUserId().id(),
                playbackId
        );
    }
}
