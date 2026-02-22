package backend.persistence.user;

import backend.domain.exception.NotFoundException;
import backend.domain.user.Role;
import backend.domain.user.User;
import backend.domain.user.UserId;
import backend.domain.user.roles.Admin;
import backend.domain.user.roles.Creator;
import backend.domain.user.roles.PremiumUser;
import backend.domain.user.roles.RegularUser;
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
    private String firstName;
    private String lastName;
    private String profilePicture;

    @ElementCollection
    @CollectionTable(name = "user_playbacks", joinColumns = @JoinColumn(name = "user_id"))
    private List<UUID> playbacks;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "user_roles", joinColumns = @JoinColumn(name = "user_id"))
    @Column(name = "role_name")
    private List<String> roles;

    public static JpaUserEntity fromDomain(User user) {
        return new JpaUserEntity(
                user.getId().id(),
                user.getUsername(),
                user.getEmail(),
                user.getFirstName(),
                user.getLastName(),
                user.getProfilePicture(),
                user.getPlaybacks().stream().map(PlaybackId::id).toList(),
                user.getRoles().stream()
                        .map(role -> role.getClass().getSimpleName())
                        .toList()
        );
    }

    public User toDomain() {
        User user = new User(
                new UserId(id),
                username,
                email,
                firstName,
                lastName,
                profilePicture,
                playbacks.stream().map(PlaybackId::new).toList()
        );

        for (String roleName : roles) {
            try {
                // Assuming all Role classes are in package backend.domain.user.roles
                // Meaning all future roles should be created in backend.domain.user.roles and extends from class Role
                // if not work just use switch case
                Class<?> clazz = Class.forName("backend.domain.user.roles." + roleName);

                if (Role.class.isAssignableFrom(clazz)) {
                    Role roleInstance = (Role) clazz.getDeclaredConstructor().newInstance();
                    user.addRole(roleInstance);
                }
            } catch (Exception e) {
                throw new NotFoundException("Role " + roleName + " not found in package backend.domain.user.roles");
            }
        }

        return user;
    }
}
