package backend.domain.user;

import backend.domain.video.PlaybackId;
import lombok.Getter;
import org.jmolecules.ddd.annotation.AggregateRoot;

import java.util.List;

//@AggregateRoot
@Getter
public class User extends RoleOwner {
    private UserId id;
    private String username;
    private String email;

    private List<PlaybackId> playbacks;

}
