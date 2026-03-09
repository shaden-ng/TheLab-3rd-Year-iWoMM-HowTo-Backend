package backend.persistence.tutorial;

import backend.domain.tutorial.TutorialId;
import backend.domain.tutorial.Engagement;
import backend.domain.tutorial.EngagementId;
import backend.domain.user.UserId;
import org.springframework.stereotype.Component;

@Component
public class JpaDomainEngagementMapper {
    public Engagement toDomain(JpaEngagementEntity entity) {
        return new Engagement(
                new EngagementId(entity.getTutorialLikeId()),
                new TutorialId(entity.getTutorialId()),
                new UserId(entity.getUserId())
        );
    }
}
