package backend.persistence.video;

import backend.domain.video.Video;
import backend.domain.video.VideoChapter;
import jakarta.persistence.Embeddable;
import lombok.NoArgsConstructor;

import java.time.LocalTime;

@Embeddable
@NoArgsConstructor
public class JpaVideoChapterEmbeddable {
    private LocalTime startTime;
    private LocalTime endTime;

    public JpaVideoChapterEmbeddable(LocalTime startTime, LocalTime endTime) {
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public static JpaVideoChapterEmbeddable fromDomain(VideoChapter videoChapter) {
        return new JpaVideoChapterEmbeddable(
                videoChapter.getStartTime(),
                videoChapter.getEndTime()
        );
    }

    public VideoChapter toDomain() {
        return new VideoChapter(
                startTime,
                endTime
        );
    }
}
