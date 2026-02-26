package backend.persistence;

import backend.domain.user.User;
import backend.domain.user.UserId;
import backend.domain.user.UserRepository;
import backend.persistence.user.JpaUserEntity;
import backend.persistence.user.JpaUserRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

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

    @Override
    public Optional<User> getUser(UserId userId) {
        return this.jpaUserRepository.findById(userId.id()).map(JpaUserEntity::toDomain);
    }

    @Override
    public void save(User user) {
        JpaUserEntity jpaUserEntity = JpaUserEntity.fromDomain(user);
        this.jpaUserRepository.save(jpaUserEntity);
    }
}
