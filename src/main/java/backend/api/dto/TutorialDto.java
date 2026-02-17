package backend.api.dto;

import backend.domain.tutorial.Theme;
import backend.domain.tutorial.Tutorial;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public record TutorialDto(UUID id, String title, String description, String videoUrl, Theme theme, List<MaterialDto> materials, boolean isApproved) {
    public static TutorialDto fromDomain(Tutorial tutorial) {
        return new TutorialDto(
                tutorial.getId().id(),
                tutorial.getTitle(),
                tutorial.getDescription(),
                tutorial.getVideoUrl(),
                tutorial.getTheme(),
                tutorial.getMaterials()
                        .stream()
                        .map(MaterialDto::fromDomain)
                        .collect(Collectors.toList()),
                tutorial.isApproved()
        );
    }
}
