package backend.domain.user;

import backend.domain.video.PlaybackRepository;
import lombok.Getter;

//@Entity
@Getter
public abstract class Role {

    private RoleOwner owner;

    void assignOwner(RoleOwner owner) {
        this.owner = owner;
    }
    public void checkCanStartPlayback(UserId userId, PlaybackRepository playbackRepository) {
        // default: allow unlimited playbacks
    }
}
