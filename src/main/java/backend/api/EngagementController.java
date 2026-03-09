package backend.api;

import backend.api.dto.EngagementDto;
import backend.api.dto.PlaybackDto;
import backend.api.dto.TutorialDto;
import backend.application.PlaybackService;
import backend.application.EngagementService;
import backend.domain.tutorial.Engagement;
import backend.domain.tutorial.TutorialId;
import backend.domain.user.UserId;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/engagement")
public class EngagementController {
    private final EngagementService engagementService;

    public EngagementController(EngagementService engagementService, PlaybackService playbackService) {
        this.engagementService = engagementService;
    }

    @PostMapping("/{tutorialId}/toggle-like")
    public ResponseEntity<Boolean> toggleLike(
            @PathVariable UUID tutorialId,
            @AuthenticationPrincipal Jwt jwt
    ){

        UserId userId = new UserId(UUID.fromString(jwt.getSubject()));
        TutorialId tId = new TutorialId(tutorialId);

        boolean liked = engagementService.toggleLike(tId, userId);

        return ResponseEntity.ok(liked);
    }

    @GetMapping("/{tutorialId}/is-liked")
    public ResponseEntity<Boolean>  isLiked(
            @PathVariable UUID tutorialId,
            @AuthenticationPrincipal Jwt jwt
    ) {
        UserId userId = new UserId(UUID.fromString(jwt.getSubject()));
        TutorialId tId = new TutorialId(tutorialId);

        boolean liked = engagementService.isLiked(tId, userId);

        return ResponseEntity.ok(liked);
    }

    @GetMapping("/{tutorialId}/engagement")
    public ResponseEntity<EngagementDto> getEngagementForTutorial(
            @PathVariable UUID tutorialId,
            @AuthenticationPrincipal Jwt jwt
    ) {
        UserId userId = new UserId(UUID.fromString(jwt.getSubject()));
        TutorialId tId =  new TutorialId(tutorialId);

        Integer likes = engagementService.getTutorialLikes(tId);
        Integer views = engagementService.getTotalPlaybacksByTutorialId(tId);

        EngagementDto engagementDto = new EngagementDto(likes, views);
        return ResponseEntity.ok(engagementDto);
    }

// couldnt get this to work
//    @PostMapping("/{tutorialId}/playback")
//    public ResponseEntity<Void> registerPlayback(@PathVariable UUID tutorialId,
//                                                 @AuthenticationPrincipal Jwt jwt){
//        UserId userId = new UserId(UUID.fromString(jwt.getSubject()));
//        TutorialId tId = new TutorialId(tutorialId);
//
//        engagementService.registerPlayback(tId, userId);
//        return ResponseEntity.ok().build();
//    }
}
