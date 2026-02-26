package backend.api.dto;

import backend.domain.video.Playback;
import org.jmolecules.ddd.annotation.ValueObject;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

@ValueObject
public record PlaybackDto(UUID id, UUID userId, LocalDate date, LocalTime startTime, LocalTime endTime, UUID tutorialId) {
    public static PlaybackDto fromDomain(Playback playback) {
        return new PlaybackDto(
                playback.getId().id(),
                playback.getUserId().id(),
                playback.getDate(),
                playback.getStartTime(),
                playback.getEndTime(),
                playback.getTutorialId().id()
        );
    }
}
