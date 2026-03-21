package backend.api.dto;

import java.util.UUID;

public record AIResultsDto(String text,
                           double timestamp,
                           String video,
                           UUID tutorialId) {
}
