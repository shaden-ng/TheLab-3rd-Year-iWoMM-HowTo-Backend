package backend.persistence.tutorial;

import backend.domain.tutorial.Tutorial;
import backend.domain.tutorial.TutorialId;
import backend.domain.user.User;
import backend.domain.user.UserId;
import backend.domain.user.UserRepository;
import backend.domain.user.roles.Admin;
import org.springframework.stereotype.Component;

@Component
public class JpaDomainTutorialMapper {
    private final UserRepository userRepository;

    public JpaDomainTutorialMapper(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Tutorial toDomain(JpaTutorialEntity entity) {

        Admin adminRole = null;

        if (entity.getApprovedBy() != null) {
            User user = userRepository.findByUsername(entity.getApprovedBy());
            if (user != null) {
                adminRole = user.as(Admin.class);
            }
        }

        return new Tutorial(
                new TutorialId(entity.getTutorialId()),
                new UserId(entity.getCreatorId()),
                entity.getTitle(),
                entity.getDescription(),
                entity.getVideo().toDomain(),
                entity.getTheme(),
                entity.getMaterials().stream()
                        .map(JpaMaterialEntity::toDomain)
                        .toList(),
                adminRole
        );
    }
}
