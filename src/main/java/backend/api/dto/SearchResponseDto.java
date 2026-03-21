package backend.api.dto;
import java.util.List;

public record SearchResponseDto(List<TutorialDto> tutorials, AIResultsDto aiResult) {
}
