package backend.persistence.youtube;

import backend.domain.video.VideoChapter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.time.Duration;
import java.util.List;

@Component
public class YouTubeClient {

    private final RestTemplate restTemplate;
    private final String apiKey;

    public YouTubeClient(RestTemplate restTemplate, @Value("${youtube.api.key}") String apiKey) {
        this.restTemplate = restTemplate;
        this.apiKey = apiKey;
    }

    public YouTubeVideoDetails getVideoDetails(String videoId) {
        String url = String.format(
                "https://www.googleapis.com/youtube/v3/videos?part=snippet,contentDetails&id=%s&key=%s",
                videoId, apiKey
        );

        VideoListResponse response = restTemplate.getForObject(url, VideoListResponse.class);

        if (response == null || response.items().isEmpty()) {
            return new YouTubeVideoDetails(List.of(), Duration.ZERO);
        }

        String description = response.items().getFirst().snippet().description();
        String durationIso = response.items().getFirst().contentDetails().duration();

        Duration videoDuration = parseDuration(durationIso);
        List<VideoChapter> chapters = ChapterParser.parse(description);

        return new YouTubeVideoDetails(chapters, videoDuration);
    }

    private Duration parseDuration(String isoDuration) {
        return Duration.parse(isoDuration);
    }
}