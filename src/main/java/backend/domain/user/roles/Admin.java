package backend.domain.user.roles;

import backend.domain.exception.UserNotAllowedException;
import backend.domain.request.Request;
import backend.domain.request.RequestType;
import backend.domain.tutorial.Tutorial;
import backend.domain.user.Role;
import backend.domain.user.User;
import lombok.Getter;

@Getter
public class Admin extends Role {

    public void approveTutorial(Tutorial tutorial) {

    }

    public void approvePremium(Request request, User user) {
        approveRoleRequest(request, user, RequestType.PREMIUM, new PremiumUser());
    }

    public void approveCreator(Request request, User user) {
        approveRoleRequest(request, user, RequestType.CREATOR, new Creator());
    }

    private void approveRoleRequest(Request request, User user, RequestType expectedType, Role newRole) {
        // Validate request type
        if (request.getRequestType() != expectedType) {
            throw new UserNotAllowedException("This request is not a " + expectedType + " request");
        }

        // Remove RegularUser role if present
        RegularUser regularUserRole = user.as(RegularUser.class);
        if (regularUserRole != null) {
            user.removeRole(regularUserRole);
        }

        // Add new role
        user.addRole(newRole);

        // Approve the request
        request.approve(((User) this.getOwner()).getId());
    }
}
