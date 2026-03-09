package backend.persistence.video;

import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface  JpaPlaybackRepository extends JpaRepository<@NonNull JpaPlaybackEntity,@NonNull UUID> {
    List<JpaPlaybackEntity> getByUserIdAndDate(UUID userId, LocalDate date);
    Optional<JpaPlaybackEntity> getByUserIdAndTutorialIdAndDate(UUID userId, UUID tutorialId, LocalDate date);
    List<JpaPlaybackEntity> getByUserId(UUID userId);
    Integer countByUserId(UUID userId);
    Integer countDistinctByUserId(UUID userId);
}
