package backend.domain.user;

import backend.domain.video.Playback;

import java.util.ArrayList;
import java.util.List;

public class User extends RoleOwner {
    private UserId id;
    private String username;
    private String email;

    private List<Playback> playbacks;

}
