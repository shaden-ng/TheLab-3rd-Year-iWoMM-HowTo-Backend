package backend.domain.tutorial;

import backend.domain.user.UserId;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class Engagement {
    private EngagementId id;
    private TutorialId tutorialId;
    private UserId userId;
}







