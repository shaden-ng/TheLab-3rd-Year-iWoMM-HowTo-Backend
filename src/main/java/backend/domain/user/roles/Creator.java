package backend.domain.user.roles;

import backend.domain.tutorial.Material;
import backend.domain.tutorial.Theme;
import backend.domain.tutorial.TutorialId;
import backend.domain.user.Role;
import backend.domain.video.Video;

import java.util.List;

public class Creator extends Role {

    private final List<TutorialId> uploadedTutorials;

    public Creator(List<TutorialId> uploadedTutorials) {
        this.uploadedTutorials = uploadedTutorials;
    }

    public void postTutorial(String title, String description, Video video, Theme theme, List<Material> materials){

    }
}
