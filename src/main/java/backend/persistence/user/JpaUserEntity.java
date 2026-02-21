package backend.persistence.user;

import jakarta.persistence.*;
import lombok.NoArgsConstructor;
import org.jmolecules.ddd.annotation.AggregateRoot;

import java.util.List;
import java.util.UUID;

@AggregateRoot
@Entity
@Table(name = "users")
@NoArgsConstructor
public class JpaUserEntity {
    @Id
    private UUID id;
    private String username;
    private String email;

    @ElementCollection
    @CollectionTable(name = "user_playbacks")
    private List<UUID> playbacks;

    public JpaUserEntity(UUID id, String username, String email, List<UUID> playbacks) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.playbacks = playbacks;
    }
}
