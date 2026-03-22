package backend.domain.user;

import backend.domain.video.PlaybackId;
import backend.domain.video.PlaybackRepository;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

//@AggregateRoot
@Getter
@AllArgsConstructor
public class User extends RoleOwner {
    public static final String DEFAULT_PROFILE_PICTURE = "https://t3.ftcdn.net/jpg/04/16/22/80/360_F_416228065_DiEbCnXVdExfMI8q6FfAmGqcHixYLHYP.jpg";

    private UserId id;
    private String username;
    private String email;
    private String firstName;
    private String lastName;
    private String profilePicture;

    private List<PlaybackId> playbacks;

    public void checkCanStartPlayback(PlaybackRepository playbackRepository) {
        getRoles().forEach(role -> role.checkCanStartPlayback(id, playbackRepository));
    }

    public void updateProfilePicture(String profilePicture) {
        this.profilePicture = profilePicture;
    }

    public void updateUsername(String username) {
        this.username = username;
    }
}
