package backend.domain.video;

import lombok.Getter;

import java.util.List;

@Getter
public class Video {
    private String url;
    private List<VideoChapter> chapters;
}
