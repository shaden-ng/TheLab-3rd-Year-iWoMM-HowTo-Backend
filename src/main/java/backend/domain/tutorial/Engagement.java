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
}







