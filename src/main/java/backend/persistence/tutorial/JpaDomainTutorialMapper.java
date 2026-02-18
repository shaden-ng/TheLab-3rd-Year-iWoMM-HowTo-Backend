package backend.persistence.tutorial;

import backend.domain.tutorial.Tutorial;
import backend.domain.tutorial.TutorialId;
import backend.domain.tutorial.TutorialRepository;
import backend.domain.user.User;
import backend.domain.user.UserRepository;
import backend.domain.user.roles.Admin;
import backend.persistence.JpaMaterialEntity;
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
                entity.getTitle(),
                entity.getDescription(),
                entity.getVideoUrl(),
                entity.getTheme(),
                entity.getMaterials().stream()
                        .map(JpaMaterialEntity::toDomain)
                        .toList(),
                adminRole
        );
    }

    public JpaTutorialEntity toEntity(Tutorial tutorial) {
        return JpaTutorialEntity.fromDomain(tutorial);
    }
}
