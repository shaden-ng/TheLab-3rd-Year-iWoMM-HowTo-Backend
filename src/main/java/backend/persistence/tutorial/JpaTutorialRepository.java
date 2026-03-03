package backend.persistence.tutorial;

import org.jspecify.annotations.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface JpaTutorialRepository extends JpaRepository<@NonNull JpaTutorialEntity,@NonNull UUID> {
    List<JpaTutorialEntity> findByTitleContainingIgnoreCase(String title);
}
