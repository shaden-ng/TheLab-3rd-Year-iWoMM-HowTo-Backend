package backend.domain.user.roles;

import backend.domain.tutorial.Material;
import backend.domain.tutorial.Theme;
import backend.domain.tutorial.Tutorial;
import backend.domain.tutorial.TutorialId;
import backend.domain.user.Role;
import backend.domain.user.UserId;
import backend.domain.video.Video;

import java.util.List;
import java.util.UUID;

public class Creator extends Role {

    public Tutorial postTutorial(UserId creatorId, String title, String description, Video video, Theme theme, List<Material> materials){
        return new Tutorial(
                new TutorialId(UUID.randomUUID()),
                creatorId,
                title,
                description,
                video,
                theme,
                materials,
                null
        );    }
}
