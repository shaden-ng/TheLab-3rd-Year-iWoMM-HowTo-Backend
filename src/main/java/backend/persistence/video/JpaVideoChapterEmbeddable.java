package backend.persistence.video;

import backend.domain.video.VideoChapter;
import jakarta.persistence.Embeddable;
import lombok.NoArgsConstructor;

import java.time.LocalTime;

@Embeddable
@NoArgsConstructor
public class JpaVideoChapterEmbeddable {
    private String chapterTitle;
    private LocalTime startTime;
    private LocalTime endTime;

    public JpaVideoChapterEmbeddable(String chapterTitle, LocalTime startTime, LocalTime endTime) {
        this.chapterTitle = chapterTitle;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public static JpaVideoChapterEmbeddable fromDomain(VideoChapter videoChapter) {
        return new JpaVideoChapterEmbeddable(
                videoChapter.getChapterTitle(),
                videoChapter.getStartTime(),
                videoChapter.getEndTime()
        );
    }

    public VideoChapter toDomain() {
        return new VideoChapter(
                chapterTitle,
                startTime,
                endTime
        );
    }
}
