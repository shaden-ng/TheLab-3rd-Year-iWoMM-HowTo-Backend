package backend.persistence.tutorial;

import backend.domain.user.UserId;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.UUID;

public interface JpaTutorialLikeRepository extends JpaRepository<JpaTutorialLikeEntity,UUID> {
    Optional<JpaTutorialLikeEntity> findByTutorialIdAndUserId(UUID tutorialId, UUID userId);
    //void delete(Optional<JpaTutorialLikeEntity> alreadyExists);
    Optional<JpaTutorialLikeEntity> findByUserId(UserId userId);
    int countByTutorialId(UUID tutorialId);
    int countByUserId(UUID userId);
}
