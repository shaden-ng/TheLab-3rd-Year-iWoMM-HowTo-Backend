package backend.persistence.youtube;

import backend.domain.video.VideoChapter;

import java.time.Duration;
import java.util.List;

public record YouTubeVideoDetails(List<VideoChapter> chapters, Duration videoDuration) {}
