package backend.domain.tutorial;

import backend.domain.user.UserId;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@AllArgsConstructor
public class TutorialLike {
    private TutorialLikeId id;
    private TutorialId tutorialId;
    private UserId userId;
}
