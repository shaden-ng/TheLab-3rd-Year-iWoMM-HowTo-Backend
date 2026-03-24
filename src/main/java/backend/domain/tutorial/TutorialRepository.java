package backend.domain.tutorial;
import backend.domain.user.UserId;

import java.util.List;
import java.util.Optional;

public interface TutorialRepository {

    Optional<Tutorial> getTutorial(TutorialId tutorialId);

    void saveTutorial(Tutorial tutorial);

    Optional<Tutorial> getTutorialByURL(String tutorialURL);

    Optional<List<Tutorial>> getTutorialsByTheme(Theme theme);

    Optional<List<Tutorial>> getAllTutorialsByCreator(UserId creatorId);
    Optional<List<Tutorial>> getTutorialsByTitle(String titlePart);
}
