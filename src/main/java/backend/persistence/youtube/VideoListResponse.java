package backend.persistence.youtube;

import java.util.List;

public record VideoListResponse(List<Item> items) {}