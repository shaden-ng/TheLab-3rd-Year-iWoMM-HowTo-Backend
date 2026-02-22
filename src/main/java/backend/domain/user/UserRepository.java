package backend.domain.user;

import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository {

    User findByUsername(String approvedBy);
    Optional<User> getUser(UserId userId);
    void save(User user);
}
