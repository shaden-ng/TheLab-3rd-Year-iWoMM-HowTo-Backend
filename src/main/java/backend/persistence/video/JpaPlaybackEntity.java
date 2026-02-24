package backend.persistence.video;

import backend.domain.tutorial.TutorialId;
import backend.domain.user.UserId;
import backend.domain.video.Playback;
import backend.domain.video.PlaybackId;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.jmolecules.ddd.annotation.AggregateRoot;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

@AggregateRoot
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "playbacks")
public class JpaPlaybackEntity {
    @Id
    private UUID id;
    private UUID userId;
    private LocalDate date;
    private LocalTime startTime;
    private LocalTime endTime;
    private UUID tutorialId;

    public static JpaPlaybackEntity fromDomain(Playback playback) {
        return new JpaPlaybackEntity(
                playback.getId().id(),
                playback.getUserId().id(),
                playback.getDate(),
                playback.getStartTime(),
                playback.getEndTime(),
                playback.getTutorialId().id()
        );
    }

    public Playback toDomain() {
        return new Playback(
                new PlaybackId(id),
                new UserId(userId),
                date,
                startTime,
                endTime,
                new TutorialId(tutorialId)
        );
    }
}
