package backend.persistence.user;

import backend.domain.user.User;
import backend.domain.user.UserId;
import backend.domain.video.PlaybackId;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.jmolecules.ddd.annotation.AggregateRoot;

import java.util.List;
import java.util.UUID;

@AggregateRoot
@Entity
@Table(name = "users")
@NoArgsConstructor
@AllArgsConstructor
public class JpaUserEntity {
    @Id
    private UUID id;
    private String username;
    private String email;

    @ElementCollection
    @CollectionTable(name = "user_playbacks")
    private List<UUID> playbacks;

    public User toDomain() {
        return new User(
                new UserId(id),
                username,
                email,
                playbacks.stream().map(PlaybackId::new).toList()
        );
    }
}
