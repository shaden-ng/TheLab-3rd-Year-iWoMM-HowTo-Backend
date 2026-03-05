package backend.api.dto;

import backend.domain.tutorial.Theme;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public record NewTutorialDto(String title, String description, MultipartFile video, Theme theme, List<MaterialDto> materials){
}
