package backend.domain.video;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@Getter
@AllArgsConstructor
public class Video {
    private String url;
    private List<VideoChapter> chapters;
}
