package backend.api;

import backend.api.dto.TutorialDto;
import backend.application.TutorialService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tutorials")
public class TutorialController {
    private final TutorialService tutorialService;

    public TutorialController(TutorialService tutorialService) {
        this.tutorialService = tutorialService;
    }

    @PostMapping("/search")
    public ResponseEntity<List<TutorialDto>> searchTutorials(@RequestParam String title) {

        List<TutorialDto> dtos = tutorialService.searchTutorials(title)
                .stream()
                .map(TutorialDto::fromDomain)
                .toList();

        return ResponseEntity.ok(dtos);
    }
}
