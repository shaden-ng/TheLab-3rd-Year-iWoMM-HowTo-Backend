package backend.api.dto;

public record PlaybackStatsDto(
        int totalPlaybacks,
        int uniqueTutorials,
        int likes
) {
}
