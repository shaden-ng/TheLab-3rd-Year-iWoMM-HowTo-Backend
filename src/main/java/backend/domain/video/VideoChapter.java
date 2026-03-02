package backend.domain.video;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalTime;

@Getter
@AllArgsConstructor
public class VideoChapter {
    private String chapterTitle;
    private LocalTime startTime;
    private LocalTime endTime;

    public void addEndTime(LocalTime endTime){
        this.endTime = endTime;
    }
}
