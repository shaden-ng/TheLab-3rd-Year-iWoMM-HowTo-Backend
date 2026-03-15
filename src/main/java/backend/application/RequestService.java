package backend.application;

import backend.domain.exception.NotFoundException;
import backend.domain.request.Request;
import backend.domain.request.RequestRepository;
import backend.domain.request.RequestType;
import backend.domain.user.UserId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class RequestService {
    private final RequestRepository dbRequestRepository;

    public RequestService(RequestRepository dbRequestRepository) {
        this.dbRequestRepository = dbRequestRepository;
    }

    public void saveRequest(Request request) {
        dbRequestRepository.saveRequest(request);
    }

    public Request getRequest(UserId userId, RequestType requestType) {
       return dbRequestRepository.getRequest(userId, requestType).orElseThrow(() -> new NotFoundException(requestType + " Request Not Found For User: " + userId ));
    }
}
