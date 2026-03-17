package backend.domain.request;

import backend.domain.user.UserId;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RequestRepository {
    void saveRequest(Request request);

    Optional<Request> getRequest(UserId userId, RequestType requestType);
}
