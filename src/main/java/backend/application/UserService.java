package backend.application;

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

}
