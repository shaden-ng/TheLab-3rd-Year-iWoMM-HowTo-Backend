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
    private UserId id;
    private String username;
    private String email;

    private List<PlaybackId> playbacks;

    public void checkCanStartPlayback(PlaybackRepository playbackRepository) {
        getRoles().forEach(role -> role.checkCanStartPlayback(id, playbackRepository));
    }

}
