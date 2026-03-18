package backend.api.dto;

public record AIResultsDto(String text,
                           double timestamp,
                           String video) {
}
