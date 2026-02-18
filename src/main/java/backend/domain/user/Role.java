package backend.domain.user;

import lombok.Getter;
import org.jmolecules.ddd.annotation.Entity;

//@Entity
@Getter
public abstract class Role {

    private RoleOwner owner;

    void assignOwner(RoleOwner owner) {
        this.owner = owner;
    }
}
