package backend.domain.video;

import backend.domain.tutorial.TutorialId;
import backend.domain.user.UserId;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.jmolecules.ddd.annotation.AggregateRoot;

import java.time.LocalDate;
import java.time.LocalTime;

@AggregateRoot
@AllArgsConstructor
@Getter
public class Playback {
    private PlaybackId id;
    private UserId userId;
    private LocalDate date;
    private LocalTime startTime;
    private LocalTime endTime;
    private TutorialId tutorialId;
}
