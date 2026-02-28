package backend.domain.user;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

//@Entity
@Getter
public class RoleOwner {

    private final List<Role> roles = new ArrayList<>();

    public void addRole(Role role) {
        role.assignOwner(this);
        roles.add(role);
    }

    public void removeRole(Role role) {
        roles.remove(role);
    }

    public <T extends Role> boolean is(Class<T> roleType) {
        return roles.stream().anyMatch(roleType::isInstance);
    }

    public <T extends Role> T as(Class<T> roleType) {
        return roles.stream()
                .filter(roleType::isInstance)
                .map(roleType::cast)
                .findFirst()
                .orElse(null);
    }
}

