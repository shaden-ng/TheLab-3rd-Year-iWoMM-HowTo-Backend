package backend.persistence.youtube;

import backend.domain.video.VideoChapter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Component
public class YouTubeClient {

    private final RestTemplate restTemplate;
    private final String apiKey;

    public YouTubeClient(RestTemplate restTemplate, @Value("${youtube.api.key}") String apiKey) {
        this.restTemplate = restTemplate;
        this.apiKey = apiKey;
    }

    public List<VideoChapter> getVideoChapters(String videoId) {
        String url = String.format(
                "https://www.googleapis.com/youtube/v3/videos?part=snippet&id=%s&key=%s",
                videoId, apiKey
        );

        VideoListResponse response = restTemplate.getForObject(url, VideoListResponse.class);

        if (response == null || response.items().isEmpty()) {
            return List.of();
        }

        String description = response.items().getFirst().snippet().description();

        return ChapterParser.parse(description);
    }
}