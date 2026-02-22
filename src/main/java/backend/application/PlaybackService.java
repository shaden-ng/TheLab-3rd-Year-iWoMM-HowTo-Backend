package backend.application;

import backend.api.dto.PlaybackDto;
import backend.domain.tutorial.TutorialId;
import backend.domain.user.User;
import backend.domain.user.UserId;
import backend.domain.user.UserRepository;
import backend.domain.user.roles.RegularUser;
import backend.domain.video.Playback;
import backend.domain.video.PlaybackId;
import backend.domain.video.PlaybackRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Optional;
import java.util.UUID;

@Service
@Transactional
public class PlaybackService {
    private final PlaybackRepository playbackRepository;
    private final UserService userService;

    public PlaybackService(PlaybackRepository playbackRepository, UserService userService) {
        this.playbackRepository = playbackRepository;
        this.userService = userService;
    }

    public Playback watchTutorialVideo(UserId userId, TutorialId tutorialId) {

        // Check daily limit
        User user = userService.getUser(userId);
        user.checkCanStartPlayback(playbackRepository);

        LocalDate today = LocalDate.now();

        //Check if User already watched video
        Optional<Playback> existingPlayback = playbackRepository.findByUserIdAndTutorialIdAndDate(userId, tutorialId, today);

        if (existingPlayback.isPresent()) {
            return existingPlayback.get();
        }

        Playback playback = new Playback(
                new PlaybackId(UUID.randomUUID()),
                userId,
                today,
                LocalTime.now(),
                null,
                tutorialId
        );
        playbackRepository.save(playback);

        return playback;
    }
}
