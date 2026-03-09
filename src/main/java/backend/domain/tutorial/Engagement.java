package backend.domain.tutorial;

import backend.domain.user.UserId;
import backend.domain.video.PlaybackId;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@AllArgsConstructor
public class Engagement {
    private EngagementId id;
    private TutorialId tutorialId;
    private UserId userId;
    private PlaybackId playbackId;

    //I use this constructor without playback ID for methods that only needs likes and so playbacks are not necessary
    public Engagement(EngagementId id, TutorialId tutorialId, UserId userId) {
        this.id = id;
        this.tutorialId = tutorialId;
        this.userId = userId;
    }
}







