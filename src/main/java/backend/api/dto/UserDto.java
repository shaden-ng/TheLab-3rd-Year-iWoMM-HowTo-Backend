package backend.api.dto;

import backend.domain.user.User;
import backend.domain.user.roles.Admin;
import backend.domain.user.roles.Creator;
import backend.domain.user.roles.PremiumUser;
import org.jmolecules.ddd.annotation.ValueObject;

import java.util.UUID;

@ValueObject
public record UserDto(UUID id, String username, String email, String firstName, String lastName, String profilePicture, boolean isPremium, boolean isCreator, boolean isAdmin) {
    public static UserDto fromDomain(User user) {
        return new UserDto(
                user.getId().id(),
                user.getUsername(),
                user.getEmail(),
                user.getFirstName(),
                user.getLastName(),
                user.getProfilePicture(),
                user.is(PremiumUser.class),
                user.is(Creator.class),
                user.is(Admin.class));
    }
}
