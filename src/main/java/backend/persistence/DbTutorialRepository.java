package backend.persistence;

import backend.domain.tutorial.Tutorial;
import backend.domain.tutorial.TutorialRepository;
import backend.persistence.tutorial.JpaDomainTutorialMapper;
import backend.persistence.tutorial.JpaTutorialRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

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
}
