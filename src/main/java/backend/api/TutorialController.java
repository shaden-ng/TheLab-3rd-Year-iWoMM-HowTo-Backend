package backend.api;

import backend.api.dto.TutorialDto;
import backend.application.TutorialService;
import backend.domain.tutorial.Tutorial;
import backend.domain.tutorial.TutorialId;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class TutorialController {
    private TutorialService tutorialService;

    public TutorialController(TutorialService tutorialService) {
        this.tutorialService = tutorialService;
    }

    @PostMapping
    public ResponseEntity<List<TutorialDto>> searchTutorials(@RequestBody String tutorialName) {

        List<TutorialDto> dtos = tutorialService.searchTutorials(tutorialName)
                .stream()
                .map(TutorialDto::fromDomain)
                .toList();

        return ResponseEntity.ok(dtos);
    }
}
