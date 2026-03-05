package backend.api.dto;

import backend.domain.video.VideoChapter;

import java.time.LocalTime;

public record VideoChapterDto(String chapterTitle, LocalTime startTime, LocalTime endTime) {
    public static VideoChapterDto fromDomain(VideoChapter videoChapter) {
        return new VideoChapterDto(
                videoChapter.getChapterTitle(),
                videoChapter.getStartTime(),
                videoChapter.getEndTime()
        );
    }
}
