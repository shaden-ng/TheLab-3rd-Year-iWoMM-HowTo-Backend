package backend.persistence.video;

import backend.domain.video.Video;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Embeddable;
import jakarta.persistence.JoinColumn;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Embeddable
@NoArgsConstructor
public class JpaVideoEmbeddable {

    private String videoUrl;
    @ElementCollection
    @CollectionTable(name = "video_chapters", joinColumns = @JoinColumn(name = "tutorial_id"))
    private List<JpaVideoChapterEmbeddable> chapters;

    public JpaVideoEmbeddable(String videoUrl, List<JpaVideoChapterEmbeddable> chapters) {
        this.videoUrl = videoUrl;
        this.chapters = chapters;
    }

    public static JpaVideoEmbeddable fromDomain(Video video) {
        return new JpaVideoEmbeddable(
                video.getVideoUrl(),
                new ArrayList<>(
                        video.getChapters()
                                .stream()
                                .map(JpaVideoChapterEmbeddable::fromDomain)
                                .toList() // wrap in ArrayList to make mutable
                )
        );
    }

    public Video toDomain() {
        return new Video(
                videoUrl,
                new ArrayList<>(
                        chapters.stream()
                                .map(JpaVideoChapterEmbeddable::toDomain)
                                .toList()
                )
        );
    }
}
