package backend.persistence.video;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface  JpaPlaybackRepository extends JpaRepository<JpaPlaybackEntity, UUID> {
    List<JpaPlaybackEntity> getByUserIdAndDate(UUID userId, LocalDate date);
}
