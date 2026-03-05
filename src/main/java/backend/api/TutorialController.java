package backend.api;

import backend.api.dto.NewTutorialDto;
import backend.api.dto.TutorialDto;
import backend.api.dto.VideoChapterDto;
import backend.application.TutorialService;
import backend.domain.tutorial.Theme;
import backend.domain.tutorial.Tutorial;
import backend.domain.tutorial.TutorialId;
import backend.domain.user.UserId;
import backend.domain.video.VideoChapter;
import lombok.NonNull;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.oauth2.jwt.Jwt;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/tutorials")
public class TutorialController {
    private final TutorialService tutorialService;

    public TutorialController(TutorialService tutorialService) {
        this.tutorialService = tutorialService;
    }

    @GetMapping("/search")
    public ResponseEntity<@NonNull List<TutorialDto>> searchTutorials(@RequestParam String title) {
        List<TutorialDto> dtos = tutorialService.searchTutorials(title)
                .stream()
                .map(TutorialDto::fromDomain)
                .toList();

        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{id}/video-chapters")
    public ResponseEntity<@NonNull List<VideoChapterDto>> getVideoChapters(@PathVariable UUID id){
        List<VideoChapter> chapters = tutorialService.getVideoChapters(new TutorialId(id));
        return ResponseEntity.ok(chapters.stream().map(VideoChapterDto::fromDomain).toList());
    }

//    @PostMapping("/upload")
//    public ResponseEntity<@NonNull TutorialDto> uploadVideo(@AuthenticationPrincipal Jwt jwt, @RequestBody NewTutorialDto newTutorialDto){
//        UserId userId = new UserId(UUID.fromString(jwt.getSubject()));
////        Tutorial addedTutorial = tutorialService.addTutorial(userId, newTutorialDto);
//        return ResponseEntity.ok(TutorialDto.fromDomain(addedTutorial));
//    }

    @GetMapping("/themes")
    public ResponseEntity<@NonNull List<Theme>> getAllThemes(){
        return ResponseEntity.ok(tutorialService.getAllThemes());
    }
}
