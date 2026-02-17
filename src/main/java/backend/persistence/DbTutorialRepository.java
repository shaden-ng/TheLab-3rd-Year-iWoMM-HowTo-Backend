package backend.persistence;

import backend.domain.tutorial.Tutorial;
import backend.domain.tutorial.TutorialRepository;
import backend.persistence.tutorial.JpaTutorialEntity;
import backend.persistence.tutorial.JpaTutorialRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class DbTutorialRepository implements TutorialRepository {

    private final JpaTutorialRepository jpaTutorialRepository;

    public DbTutorialRepository(JpaTutorialRepository jpaTutorialRepository) {
        this.jpaTutorialRepository = jpaTutorialRepository;
    }

    @Override
    public List<Tutorial> searchTutorials(String tutorialName) {
        return jpaTutorialRepository.findAllByTitle(tutorialName)
                .stream()
                .map(JpaTutorialEntity::toDomain)
                .toList();
    }
}
