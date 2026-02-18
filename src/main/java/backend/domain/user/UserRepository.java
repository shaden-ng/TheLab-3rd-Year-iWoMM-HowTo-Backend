package backend.domain.user;

public interface UserRepository {
    User findByUsername(String approvedBy);
}
