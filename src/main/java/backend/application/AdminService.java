package backend.application;

import backend.domain.exception.NotFoundException;
import backend.domain.request.Request;
import backend.domain.request.RequestType;
import backend.domain.user.User;
import backend.domain.user.UserId;
import backend.domain.user.roles.Admin;
import backend.domain.user.roles.Creator;
import backend.domain.user.roles.PremiumUser;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Transactional
public class AdminService {
    private final RequestService requestService;
    private final UserService userService;

    public AdminService(RequestService requestService, UserService userService) {
        this.requestService = requestService;
        this.userService = userService;
    }

    public Request acceptRequest(UserId adminId, String id, String type) {
        if (userService.isNotValidRequestType(type)) {
            throw new NotFoundException("RequestType Not Found With Name: " + type);
        }

        UserId userId = new UserId(UUID.fromString(id));
        User user = userService.getUser(userId).orElseThrow(() -> new NotFoundException("User Not Found With Id: " + id));

        RequestType requestType = RequestType.valueOf(type.toUpperCase());
        Request request = requestService.getRequest(userId, requestType).orElseThrow(() -> new NotFoundException(requestType + " Request Not Found For User: " + userId.id()));

        // If request is already approved do nothing
        if (request.getApprovedBy() != null) {
            return request;
        }

        User admin = userService.getUser(adminId).orElseThrow(() -> new NotFoundException("Admin Not Found With Id: " + id));
        Admin adminRole = admin.as(Admin.class);
        if (adminRole == null) {
            throw new NotFoundException("User is not an admin");
        }

        // Get the appropriate role based on request type
        switch (requestType) {
            case PREMIUM:
                adminRole.approveRoleRequest(request, user, requestType, new PremiumUser());
                break;
            case CREATOR:
                adminRole.approveRoleRequest(request, user, requestType, new Creator());
                break;
            default:
                throw new NotFoundException("Unknown request type: " + requestType);
        }

        requestService.saveRequest(request);
        userService.saveUser(user);
        return request;
    }
}
