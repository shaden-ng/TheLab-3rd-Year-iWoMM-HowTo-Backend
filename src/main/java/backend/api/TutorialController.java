package backend.api;

import backend.api.dto.*;
import backend.application.TutorialService;
import backend.domain.tutorial.Theme;
import backend.domain.tutorial.Tutorial;
import backend.domain.tutorial.TutorialId;
import backend.domain.user.UserId;
import backend.domain.video.VideoChapter;
import lombok.NonNull;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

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
    public ResponseEntity<@NonNull SearchResponseDto> searchTutorials(@RequestParam String query) {
        SearchResponseDto response = tutorialService.searchTutorials(query);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}/video-chapters")
    public ResponseEntity<@NonNull List<VideoChapterDto>> getVideoChapters(@PathVariable UUID id){
        List<VideoChapter> chapters = tutorialService.getVideoChapters(new TutorialId(id));
        return ResponseEntity.ok(chapters.stream().map(VideoChapterDto::fromDomain).toList());
    }

    @GetMapping("/themes")
    public ResponseEntity<@NonNull List<Theme>> getAllThemes(){
        return ResponseEntity.ok(tutorialService.getAllThemes());
    }

    @PostMapping
    public ResponseEntity<@NonNull TutorialDto> createTutorial(@AuthenticationPrincipal Jwt jwt, @RequestBody NewTutorialDto dto) {
        UserId userId = new UserId(UUID.fromString(jwt.getSubject()));
        Tutorial tutorial = tutorialService.addTutorial(userId, dto);
        return ResponseEntity.ok(TutorialDto.fromDomain(tutorial));
    }

    @GetMapping("/{id}")
    public ResponseEntity<@NonNull TutorialDto> getTutorial(@PathVariable String id){
        TutorialId tutorialId = new TutorialId(UUID.fromString(id));
        Tutorial tutorial = tutorialService.getTutorial(tutorialId);
        return ResponseEntity.ok(TutorialDto.fromDomain(tutorial));
    }

    @GetMapping("/mine")
    public ResponseEntity<@NonNull List<TutorialDto>> getTutorialsByCreator(@AuthenticationPrincipal Jwt jwt){
        UserId userId = new UserId(UUID.fromString(jwt.getSubject()));
        List<Tutorial> tutorials = tutorialService.getTutorialsByCreator(userId);
        List<TutorialDto> tutorialDtos = tutorials.stream()
                .map(TutorialDto::fromDomain)
                .toList();
        return ResponseEntity.ok(tutorialDtos);
    }

    @GetMapping("/by-theme")
    public ResponseEntity<@NonNull List<TutorialDto>> getTutorialsByTheme(@RequestParam String theme){
        List<Tutorial> tutorialsByTheme = tutorialService.getTutorialsByTheme(theme);
        List<TutorialDto> tutorialDtos = tutorialsByTheme.stream()
                .map(TutorialDto::fromDomain)
                .toList();
        return ResponseEntity.ok(tutorialDtos);
    }
}
