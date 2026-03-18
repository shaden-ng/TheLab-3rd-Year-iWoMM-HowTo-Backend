package backend.domain.tutorial;
import backend.api.dto.TutorialDto;

import java.util.List;
import java.util.Optional;

public interface TutorialRepository {

    List<Tutorial> searchTutorials(String title);

    Optional<Tutorial> getTutorial(TutorialId tutorialId);

    void saveTutorial(Tutorial tutorial);

    Optional<Tutorial> getTutorialByURL(String tutorialURL);

    Optional<List<Tutorial>> getTutorialsByTheme(Theme theme);
}
