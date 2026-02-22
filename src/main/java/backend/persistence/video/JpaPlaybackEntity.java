package backend.persistence.video;

import backend.domain.video.Playback;
import backend.persistence.tutorial.JpaMaterialEntity;
import backend.persistence.tutorial.JpaTutorialEntity;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.jmolecules.ddd.annotation.AggregateRoot;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

@AggregateRoot
@NoArgsConstructor
@AllArgsConstructor
public class JpaPlaybackEntity {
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

}
