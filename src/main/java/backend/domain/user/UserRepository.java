package backend.domain.user;

import org.springframework.stereotype.Repository;

public interface UserRepository {
    User findByUsername(String approvedBy);
}
