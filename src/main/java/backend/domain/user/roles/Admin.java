package backend.domain.user.roles;

import backend.domain.tutorial.Tutorial;
import backend.domain.user.Role;
import lombok.Getter;

@Getter
public class Admin extends Role {
    private String username;

    public Admin(String username) {
        this.username = username;
    }

    public void approveTutorial(Tutorial tutorial) {

    }
}
