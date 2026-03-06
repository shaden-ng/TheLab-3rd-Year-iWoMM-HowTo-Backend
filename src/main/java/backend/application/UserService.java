package backend.application;

import backend.domain.exception.NotFoundException;
import backend.domain.user.User;
import backend.domain.user.UserId;
import backend.domain.user.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@Transactional
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Optional<User> getUser(UserId userId) {
        return this.userRepository.getUser(userId);
    }

    public User addUser(User user) {
        this.userRepository.save(user);
        return user;
    }
    public void updateProfile(UserId userId, String username, String profilePictureUrl) {
        User user = userRepository.getUser(userId)
                .orElseThrow(() -> new NotFoundException("User not found"));

        if (username != null) {
            user.setUsername(username);
        }

        if (profilePictureUrl != null) {
            user.setProfilePicture(profilePictureUrl);
        }

        userRepository.save(user);
    }

}
