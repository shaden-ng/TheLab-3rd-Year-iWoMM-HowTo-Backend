package backend.api.dto;

public record UserStatsDto(
        int totalPlaybacks,
        int uniqueTutorials,
        long totalWatchMinutes
) {
}
