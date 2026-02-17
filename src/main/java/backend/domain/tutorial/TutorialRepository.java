package backend.domain.tutorial;

import java.util.List;

public interface TutorialRepository {

    List<Tutorial> searchTutorials(String tutorialName);
}
