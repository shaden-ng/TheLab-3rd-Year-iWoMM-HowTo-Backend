package backend.persistence.video;

import backend.domain.video.Video;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Embeddable;
import lombok.NoArgsConstructor;

import java.util.List;

@Embeddable
@NoArgsConstructor
public class JpaVideoEmbeddable {

    private String url;
    @ElementCollection
    private List<JpaVideoChapterEmbeddable> chapters;

    public JpaVideoEmbeddable(String url, List<JpaVideoChapterEmbeddable> chapters) {
        this.url = url;
        this.chapters = chapters;
    }

    public static JpaVideoEmbeddable fromDomain(Video video) {
        return new JpaVideoEmbeddable(
                video.getUrl(),
                video.getChapters()
                        .stream()
                        .map(JpaVideoChapterEmbeddable::fromDomain)
                        .toList()
        );
    }

    public Video toDomain() {
        return new Video(
                url,
                chapters.stream()
                        .map(JpaVideoChapterEmbeddable::toDomain)
                        .toList()
        );
    }
}
