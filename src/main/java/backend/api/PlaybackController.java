package backend.api;

import backend.api.dto.PlaybackDto;
import backend.application.PlaybackService;
import backend.domain.tutorial.TutorialId;
import backend.domain.user.UserId;
import backend.domain.video.Playback;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/playbacks")
public class PlaybackController {
    private final PlaybackService playbackService;

    public PlaybackController(PlaybackService playbackService) {
        this.playbackService = playbackService;
    }

    @PostMapping("/watch-video")
    public ResponseEntity<PlaybackDto> watchTutorialVideo(@AuthenticationPrincipal Jwt jwt, @RequestParam UUID id) {
        UserId userId = new UserId(UUID.fromString(jwt.getSubject()));
        TutorialId tutorialId = new TutorialId(id);

        Playback playback = playbackService.watchTutorialVideo(userId, tutorialId);
        return ResponseEntity.ok(PlaybackDto.fromDomain(playback));
    }

    //TODO refactor frontend add video entity
}
