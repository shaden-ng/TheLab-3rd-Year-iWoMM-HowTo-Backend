package backend.api;

import backend.api.dto.UpdateProfileDto;
import backend.api.dto.UserDto;
import backend.application.UserService;
import backend.domain.exception.NotFoundException;
import backend.domain.request.RequestType;
import backend.domain.user.User;
import backend.domain.user.UserId;
import lombok.NonNull;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/me")
    public UserDto getCurrentUser(@AuthenticationPrincipal Jwt jwt) {
        UserId userId = new UserId(UUID.fromString(jwt.getSubject()));
        User user = userService.getUser(userId)
                .orElseThrow(() -> new NotFoundException("User not found"));
        return UserDto.fromDomain(user);
    }

    @PutMapping("/me")
    public ResponseEntity<@NonNull Void> updateProfile(@AuthenticationPrincipal Jwt jwt, @RequestBody UpdateProfileDto updateProfileDto) {
        UserId userId = new UserId(UUID.fromString(jwt.getSubject()));
        userService.updateProfile(userId, updateProfileDto.username(), updateProfileDto.profilePicture());
        return ResponseEntity.ok().build();
    }

    @PostMapping("/request/{type}")
    public ResponseEntity<@NonNull Void> sendPremiumRequest(@AuthenticationPrincipal Jwt jwt, @PathVariable String type) {
        UserId userId = new UserId(UUID.fromString(jwt.getSubject()));
        userService.sendRequest(userId, type);
        return ResponseEntity.ok().build();
    }
}
