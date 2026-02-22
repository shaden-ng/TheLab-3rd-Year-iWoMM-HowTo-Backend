package backend.domain.video;

import lombok.Getter;

import java.time.LocalTime;

@Getter
public class VideoChapter {
    private LocalTime startTime;
    private LocalTime endTime;
}
