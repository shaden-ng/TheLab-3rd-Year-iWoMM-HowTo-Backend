package backend.domain.user;

import org.jmolecules.ddd.annotation.Entity;

import java.util.ArrayList;
import java.util.List;

//@Entity
public class RoleOwner {

    private List<Role> roles = new ArrayList<>();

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

