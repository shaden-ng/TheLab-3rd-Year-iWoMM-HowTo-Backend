package backend.persistence.tutorial;

import backend.domain.tutorial.TutorialId;
import backend.domain.user.UserId;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.UUID;

public interface JpaEngagementRepository extends JpaRepository<JpaEngagementEntity,UUID> {
    Optional<JpaEngagementEntity> findByTutorialIdAndUserId(UUID tutorialId, UUID userId);
    //void delete(Optional<JpaTutorialLikeEntity> alreadyExists);
    Optional<JpaEngagementEntity> findByUserId(UserId userId);
    int countByTutorialId(UUID tutorialId);
    int countByUserId(UUID userId);
    int countTotalPlaybacksByTutorialId(UUID tutorialId);
}
