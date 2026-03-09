package backend.persistence.tutorial;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.UUID;

public interface JpaEngagementRepository extends JpaRepository<JpaEngagementEntity,UUID> {
    Optional<JpaEngagementEntity> findByTutorialIdAndUserId(UUID tutorialId, UUID userId);
    //void delete(Optional<JpaTutorialLikeEntity> alreadyExists);
    Optional<JpaEngagementEntity> findByUserId(UUID userId);
    int countByTutorialId(UUID tutorialId);
    int countByUserId(UUID userId);
    int countByTutorialIdAndPlaybackIdIsNotNull(UUID tutorialId);
}
