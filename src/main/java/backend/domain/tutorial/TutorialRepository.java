package backend.domain.tutorial;
import java.util.List;
import java.util.Optional;

public interface TutorialRepository {

    Optional<Tutorial> getTutorial(TutorialId tutorialId);

    void saveTutorial(Tutorial tutorial);

    Optional<Tutorial> getTutorialByURL(String tutorialURL);

    Optional<List<Tutorial>> getTutorialsByTheme(Theme theme);
}
