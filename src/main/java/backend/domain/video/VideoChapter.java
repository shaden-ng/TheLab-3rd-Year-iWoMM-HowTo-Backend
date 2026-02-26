package backend.domain.video;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalTime;

@Getter
@AllArgsConstructor
public class VideoChapter {
    private LocalTime startTime;
    private LocalTime endTime;
}
