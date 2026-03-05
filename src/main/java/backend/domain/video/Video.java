package backend.domain.video;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@Getter
@AllArgsConstructor
public class Video {
    private String videoUrl;
    private List<VideoChapter> chapters;

    public boolean isYoutubeVideo() {
        return videoUrl != null && videoUrl.matches(
                "^(?:https?://)?(?:www\\.|m\\.)?" +
                        "(?:youtube\\.com|youtu\\.be|youtube-nocookie\\.com)/" +
                        "(?:watch\\?v=|embed/|shorts/|v/|live/|watch\\?.+&v=)?" +
                        "([a-zA-Z0-9_-]{11})"
        );
    }

    public String getYoutubeId() {
        if (!isYoutubeVideo()) return null;

        // Regex to extract the video ID from different YouTube URL formats
        String pattern =
                "^(?:https?://)?(?:www\\.|m\\.)?" +
                        "(?:youtube\\.com|youtu\\.be|youtube-nocookie\\.com)/" +
                        "(?:watch\\?v=|embed/|shorts/|v/|live/|watch\\?.+&v=)?" +
                        "([a-zA-Z0-9_-]{11})";

        java.util.regex.Pattern compiled = java.util.regex.Pattern.compile(pattern);
        java.util.regex.Matcher matcher = compiled.matcher(videoUrl);

        if (matcher.find()) {
            return matcher.group(1); // group 1 is the video ID
        }

        return null;
    }

}
