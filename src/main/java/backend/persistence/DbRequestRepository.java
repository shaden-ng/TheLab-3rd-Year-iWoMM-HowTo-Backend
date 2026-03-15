package backend.persistence;

import backend.domain.request.Request;
import backend.domain.request.RequestId;
import backend.domain.request.RequestRepository;
import backend.domain.request.RequestType;
import backend.domain.user.UserId;
import backend.persistence.request.JpaRequestEntity;
import backend.persistence.request.JpaRequestRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class DbRequestRepository implements RequestRepository {
    private final JpaRequestRepository jpaRequestRepository;

    public DbRequestRepository(JpaRequestRepository jpaRequestRepository) {
        this.jpaRequestRepository = jpaRequestRepository;
    }

    @Override
    public void saveRequest(Request request) {
        jpaRequestRepository.save(JpaRequestEntity.fromDomain(request));
    }

    @Override
    public Optional<Request> getRequest(UserId userId, RequestType requestType) {
        return jpaRequestRepository.findByUserIdAndRequestType(userId.id(), requestType).map(JpaRequestEntity::toDomain);
    }
}
