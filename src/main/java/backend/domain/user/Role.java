package backend.domain.user;

import lombok.Getter;

@Getter
public abstract class Role {

    private RoleOwner owner;

    void assignOwner(RoleOwner owner) {
        this.owner = owner;
    }
}
