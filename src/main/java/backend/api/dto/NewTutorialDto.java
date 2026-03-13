package backend.api.dto;

import java.util.List;

public record NewTutorialDto(String title, String description, String videoUrl, String theme, List<MaterialDto> materials){
}
