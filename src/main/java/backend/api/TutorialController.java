package backend.api;

import backend.api.dto.SearchTutorialRequest;
import backend.api.dto.TutorialDto;
import backend.application.TutorialService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/tutorials")
public class TutorialController {
    private TutorialService tutorialService;

    public TutorialController(TutorialService tutorialService) {
        this.tutorialService = tutorialService;
    }

    @PostMapping
    public ResponseEntity<List<TutorialDto>> searchTutorials(@RequestBody SearchTutorialRequest searchTutorialRequest) {

        List<TutorialDto> dtos = tutorialService.searchTutorials(searchTutorialRequest.tutorialName())
                .stream()
                .map(TutorialDto::fromDomain)
                .toList();

        return ResponseEntity.ok(dtos);
    }
}
