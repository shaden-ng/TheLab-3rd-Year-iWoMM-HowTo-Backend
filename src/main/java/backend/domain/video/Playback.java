package backend.domain.video;

import org.jmolecules.ddd.annotation.AggregateRoot;

import java.time.LocalDate;
import java.time.LocalTime;

@AggregateRoot
public class Playback {
    private PlaybackId id;
    private LocalDate date;
    private LocalTime startTime;
    private LocalTime endTime;
    private Video video;
}
