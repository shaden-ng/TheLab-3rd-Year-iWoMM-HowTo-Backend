package backend.persistence.tutorial;

import backend.domain.tutorial.Tutorial;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface JpaTutorialRepository extends JpaRepository<JpaTutorialEntity, UUID> {
    List<Tutorial> findAllByTitle(String tutorialName);
}
