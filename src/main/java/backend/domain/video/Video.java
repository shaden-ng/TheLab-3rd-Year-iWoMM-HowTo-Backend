package backend.domain.video;

import org.jmolecules.ddd.annotation.Entity;

@Entity
public class Video {
    private String url;
    private VideoChapters chapters;
}
