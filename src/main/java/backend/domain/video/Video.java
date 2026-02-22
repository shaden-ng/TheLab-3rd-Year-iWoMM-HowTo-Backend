package backend.domain.video;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@Getter
@AllArgsConstructor
public class Video {
    private String videoUrl;
    private List<VideoChapter> chapters;
}
