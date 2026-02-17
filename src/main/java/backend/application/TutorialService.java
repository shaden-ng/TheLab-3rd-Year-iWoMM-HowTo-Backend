package backend.application;

import backend.domain.tutorial.Tutorial;
import backend.domain.tutorial.TutorialRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class TutorialService {

    private TutorialRepository dbTutorialRepository;

    public List<Tutorial> searchTutorials(String tutorialName) {
        return dbTutorialRepository.searchTutorials(tutorialName);
    }
}
