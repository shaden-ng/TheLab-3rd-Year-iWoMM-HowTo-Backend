package backend.identity;

import backend.application.UserService;
import backend.domain.user.User;
import backend.domain.user.UserId;
import backend.domain.user.roles.RegularUser;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.swing.*;
import java.util.ArrayList;
import java.util.UUID;

@Service
@Transactional
public class UserAuthenticationService {
    private final UserService userService;

    public UserAuthenticationService(UserService userService) {
        this.userService = userService;
    }

    public void getOrCreateUser(Jwt jwt){
        String keycloakUserId = jwt.getSubject();
        UserId userId = new UserId(UUID.fromString(keycloakUserId));

        this.userService.getUser(userId).orElseGet(() -> createUserFromJwt(jwt, userId));
    }

    private User createUserFromJwt(Jwt jwt, UserId userId) {
        String username = jwt.getClaimAsString("preferred_username");
        String email = jwt.getClaimAsString("email");
        String firstName = jwt.getClaimAsString("given_name");
        String lastName = jwt.getClaimAsString("family_name");

        User user = new User(userId,username, email, firstName, lastName, User.DEFAULT_PROFILE_PICTURE, new ArrayList<>());
        user.addRole(new RegularUser());
        return userService.addUser(user);
    }
}
