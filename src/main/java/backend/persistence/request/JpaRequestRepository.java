package backend.persistence.request;

import backend.domain.request.RequestType;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface JpaRequestRepository extends JpaRepository<@NonNull JpaRequestEntity, @NonNull UUID> {
    Optional<JpaRequestEntity> findByUserIdAndRequestType(UUID id, RequestType requestType);
}
