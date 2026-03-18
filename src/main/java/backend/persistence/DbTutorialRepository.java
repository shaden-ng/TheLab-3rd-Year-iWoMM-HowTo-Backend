package backend.persistence;
import backend.domain.tutorial.Theme;
import backend.domain.tutorial.Tutorial;
import backend.domain.tutorial.TutorialId;
import backend.domain.tutorial.TutorialRepository;
import backend.persistence.tutorial.JpaDomainTutorialMapper;
import backend.persistence.tutorial.JpaTutorialEntity;
import backend.persistence.tutorial.JpaTutorialRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class DbTutorialRepository implements TutorialRepository {

    private final JpaTutorialRepository jpaTutorialRepository;
    private final JpaDomainTutorialMapper mapper;

    public DbTutorialRepository(JpaTutorialRepository jpaTutorialRepository, JpaDomainTutorialMapper mapper) {
        this.jpaTutorialRepository = jpaTutorialRepository;
        this.mapper = mapper;
    }

    @Override
    public List<Tutorial> searchTutorials(String title) {
        return jpaTutorialRepository.findByTitleContainingIgnoreCase(title)
                .stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public Optional<Tutorial> getTutorial(TutorialId tutorialId) {
        return jpaTutorialRepository.findById(tutorialId.id()).map(mapper::toDomain);
    }

    @Override
    public void saveTutorial(Tutorial tutorial) {
        jpaTutorialRepository.save(JpaTutorialEntity.fromDomain(tutorial));
    }

    @Override
    public Optional<Tutorial> getTutorialByURL(String tutorialURL) {
        return jpaTutorialRepository.findByVideo_VideoUrl(tutorialURL).map(mapper::toDomain);
    }

    @Override
    public Optional<List<Tutorial>> getTutorialsByTheme(Theme theme) {
        return jpaTutorialRepository.findByTheme(theme)
                .map(entities -> entities.stream()         // Convert List<JpaTutorialEntity> to Stream<JpaTutorialEntity>
                        .map(mapper::toDomain)                  // Map each entity to Tutorial
                        .collect(Collectors.toList()));         // Collect the results back into a List<Tutorial>
    }
}
