package backend.persistence;

import backend.domain.user.User;
import backend.domain.user.UserRepository;
import backend.persistence.user.JpaUserRepository;
import org.springframework.stereotype.Repository;

@Repository
public class DbUserRepository implements UserRepository {
    private final JpaUserRepository jpaUserRepository;

    public DbUserRepository(JpaUserRepository jpaUserRepository) {
        this.jpaUserRepository = jpaUserRepository;
    }

    @Override
    public User findByUsername(String approvedBy) {
        return this.jpaUserRepository.findByUsername(approvedBy);
    }
}
