package backend.persistence.tutorial;

import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.UUID;

public interface JpaEngagementRepository extends JpaRepository<@NonNull JpaEngagementEntity,@NonNull UUID> {
    Optional<JpaEngagementEntity> findByTutorialIdAndUserId(UUID tutorialId, UUID userId);
    Optional<JpaEngagementEntity> findByUserId(UUID userId);
    int countByTutorialId(UUID tutorialId);
    int countByUserId(UUID userId);
}
