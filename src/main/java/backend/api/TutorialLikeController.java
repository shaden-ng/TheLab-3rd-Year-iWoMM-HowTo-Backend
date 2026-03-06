package backend.api;

import backend.application.TutorialLikeService;
import backend.domain.tutorial.TutorialId;
import backend.domain.user.UserId;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("api/tutorial-likes")
public class TutorialLikeController {
    private final TutorialLikeService tutorialLikeService;

    public TutorialLikeController(TutorialLikeService tutorialLikeService) {
        this.tutorialLikeService = tutorialLikeService;
    }

    @PostMapping("/{tutorialId}")
    public ResponseEntity<Boolean> toggleLike(
            @PathVariable UUID tutorialId,
            @AuthenticationPrincipal Jwt jwt
    ){

        UserId userId = new UserId(UUID.fromString(jwt.getSubject()));
        TutorialId tId = new TutorialId(tutorialId);

        boolean liked = tutorialLikeService.toggleLike(tId, userId);

        return ResponseEntity.ok(liked);
    }

    @GetMapping("/{tutorialId}")
    public ResponseEntity<Boolean>  isLiked(
            @PathVariable UUID tutorialId,
            @AuthenticationPrincipal Jwt jwt
    ) {
        UserId userId = new UserId(UUID.fromString(jwt.getSubject()));
        TutorialId tId = new TutorialId(tutorialId);

        boolean liked = tutorialLikeService.isLiked(tId, userId);

        return ResponseEntity.ok(liked);
    }


}
