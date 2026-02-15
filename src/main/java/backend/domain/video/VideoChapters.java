package backend.domain.video;

import org.jmolecules.ddd.annotation.Entity;

import java.time.LocalTime;

@Entity
public class VideoChapters {
    private LocalTime startTime;
    private LocalTime endTime;
}
