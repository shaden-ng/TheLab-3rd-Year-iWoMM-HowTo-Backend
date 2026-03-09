package backend.api.dto;

public record UpdateProfileDto(
        String username,
        String profilePicture
) {
}

