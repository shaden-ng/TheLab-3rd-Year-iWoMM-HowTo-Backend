package backend.persistence.tutorial;

import backend.api.dto.TutorialDto;
import backend.domain.tutorial.Theme;
import backend.domain.tutorial.Tutorial;
import org.jspecify.annotations.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface JpaTutorialRepository extends JpaRepository<@NonNull JpaTutorialEntity,@NonNull UUID> {
    List<JpaTutorialEntity> findByTitleContainingIgnoreCase(String title);

    Optional<JpaTutorialEntity> findByVideo_VideoUrl(String videoVideoUrl);

    Optional<List<JpaTutorialEntity>> findByTheme(Theme theme);
}
