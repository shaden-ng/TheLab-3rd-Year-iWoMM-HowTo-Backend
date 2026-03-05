package backend.api;

import backend.api.dto.PlaybackDto;
import backend.api.dto.PlaybackStatsDto;
import backend.application.PlaybackService;
import backend.domain.tutorial.TutorialId;
import backend.domain.user.UserId;
import backend.domain.video.Playback;
import lombok.NonNull;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/playbacks")
public class PlaybackController {
    private final PlaybackService playbackService;

    public PlaybackController(PlaybackService playbackService) {
        this.playbackService = playbackService;
    }

    @PostMapping("/watch-video/{id}")
    public ResponseEntity<@NonNull PlaybackDto> watchTutorialVideo(@AuthenticationPrincipal Jwt jwt, @PathVariable UUID id) {
        UserId userId = new UserId(UUID.fromString(jwt.getSubject()));
        TutorialId tutorialId = new TutorialId(id);

        Playback playback = playbackService.watchTutorialVideo(userId, tutorialId);
        return ResponseEntity.ok(PlaybackDto.fromDomain(playback));
    }

    @GetMapping("/videos-left")
    public ResponseEntity<@NonNull Integer> getVideosAmountToday(@AuthenticationPrincipal Jwt jwt){
        UserId userId = new UserId(UUID.fromString(jwt.getSubject()));
        return ResponseEntity.ok(playbackService.getVideosAmountToday(userId));
    }

    @GetMapping("/me/stats")
    public PlaybackStatsDto getUserStats(@AuthenticationPrincipal Jwt jwt) {
        UserId userId = new UserId(UUID.fromString(jwt.getSubject()));
        return this.playbackService.getPlaybackStatsOfUser(userId);
    }
}
