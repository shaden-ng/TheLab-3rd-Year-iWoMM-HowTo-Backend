package backend.api.dto;

import backend.domain.tutorial.Theme;
import backend.domain.tutorial.Tutorial;
import org.jmolecules.ddd.annotation.ValueObject;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@ValueObject
public record TutorialDto(UUID id, UUID creatorId, String title, String description, String videoUrl, Theme theme, List<MaterialDto> materials, boolean isApproved, boolean isYoutubeVideo) {
    public static TutorialDto fromDomain(Tutorial tutorial) {
        return new TutorialDto(
                tutorial.getId().id(),
                tutorial.getCreatorId().id(),
                tutorial.getTitle(),
                tutorial.getDescription(),
                tutorial.getVideo().getVideoUrl(),
                tutorial.getTheme(),
                tutorial.getMaterials()
                        .stream()
                        .map(MaterialDto::fromDomain)
                        .collect(Collectors.toList()),
                tutorial.isApproved(),
                tutorial.getVideo().isYoutubeVideo()
        );
    }
}
