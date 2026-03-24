package backend.api;

import backend.api.dto.EngagementDto;
import backend.application.EngagementService;
import backend.domain.tutorial.TutorialId;
import backend.domain.user.UserId;
import lombok.NonNull;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/engagement")
public class EngagementController {
    private final EngagementService engagementService;

    public EngagementController(EngagementService engagementService) {
        this.engagementService = engagementService;
    }

    @PostMapping("/{tutorialId}/toggle-like")
    public ResponseEntity<@NonNull Boolean> toggleLike(@AuthenticationPrincipal Jwt jwt, @PathVariable UUID tutorialId){
        UserId userId = new UserId(UUID.fromString(jwt.getSubject()));
        TutorialId tId = new TutorialId(tutorialId);

        boolean liked = engagementService.toggleLike(tId, userId);

        return ResponseEntity.ok(liked);
    }

    @GetMapping("/{tutorialId}/is-liked")
    public ResponseEntity<@NonNull Boolean>  isLiked(@AuthenticationPrincipal Jwt jwt,@PathVariable UUID tutorialId) {
        UserId userId = new UserId(UUID.fromString(jwt.getSubject()));
        TutorialId tId = new TutorialId(tutorialId);

        boolean liked = engagementService.isLiked(tId, userId);

        return ResponseEntity.ok(liked);
    }

    @GetMapping("/{tutorialId}/engagement")
    public ResponseEntity<@NonNull EngagementDto> getEngagementForTutorial(@PathVariable UUID tutorialId) {
        TutorialId tId =  new TutorialId(tutorialId);
        int likes = engagementService.getTutorialLikes(tId);
        EngagementDto engagementDto = new EngagementDto(likes);
        return ResponseEntity.ok(engagementDto);
    }
}
