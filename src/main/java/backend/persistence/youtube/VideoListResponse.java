package backend.persistence.youtube;

import java.util.List;

public record VideoListResponse(List<Item> items) {
    public record Item(
            Snippet snippet,
            ContentDetails contentDetails
    ) {}

    public record Snippet(
            String description
    ) {}

    public record ContentDetails(
            String duration
    ) {}
}