package backend.domain.tutorial;

import java.util.List;
import java.util.Optional;

public interface TutorialRepository {

    List<Tutorial> searchTutorials(String title);

    Optional<Tutorial> getTutorial(TutorialId tutorialId);

    void saveTutorial(Tutorial tutorial);
}
