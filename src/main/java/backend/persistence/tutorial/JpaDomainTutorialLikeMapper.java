package backend.persistence.tutorial;

import backend.domain.tutorial.TutorialId;
import backend.domain.tutorial.TutorialLike;
import backend.domain.tutorial.TutorialLikeId;
import backend.domain.user.UserId;
import org.springframework.stereotype.Component;

@Component
public class JpaDomainTutorialLikeMapper {
    public TutorialLike toDomain(JpaTutorialLikeEntity entity) {
        return new TutorialLike(
                new TutorialLikeId(entity.getTutorialLikeId()),
                new TutorialId(entity.getTutorialId()),
                new UserId(entity.getUserId())
        );
    }
}
