package backend.application;

import backend.api.dto.PlaybackStatsDto;
import backend.domain.exception.NotFoundException;
import backend.domain.tutorial.TutorialId;
import backend.domain.user.User;
import backend.domain.user.UserId;
import backend.domain.user.roles.PremiumUser;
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
    private final TutorialLikeService tutorialLikeService;

    public PlaybackService(PlaybackRepository playbackRepository, UserService userService, TutorialLikeService tutorialLikeService) {
        this.playbackRepository = playbackRepository;
        this.userService = userService;
        this.tutorialLikeService = tutorialLikeService;
    }

    public Playback watchTutorialVideo(UserId userId, TutorialId tutorialId) {
        LocalDate today = LocalDate.now();

        //Check if User already watched video
        Optional<Playback> existingPlayback = playbackRepository.findByUserIdAndTutorialIdAndDate(userId, tutorialId, today);

        if (existingPlayback.isPresent()) {

            return existingPlayback.get();
        }

        // Check daily limit
        User user = userService.getUser(userId).orElseThrow(() -> new NotFoundException("User Not Found with id: " + userId.id()));
        user.checkCanStartPlayback(playbackRepository);

        Playback playback = new Playback(
                new PlaybackId(UUID.randomUUID()),
                userId,
                today,
                LocalTime.now(),
                null, //TODO update with api call when user leaves video page
                tutorialId
        );
        playbackRepository.save(playback);

        return playback;
    }

    public Integer getVideosAmountToday(UserId userId) {
        User user = userService.getUser(userId).orElseThrow(() -> new NotFoundException("User Not Found with id: " + userId.id()));
        if(user.is(PremiumUser.class)) return -1; // consisting invalid number so that it can be turned into a unlimited symbol
        int watchedVideosAmount = playbackRepository.countByUserIdAndDate(userId, LocalDate.now());
        return RegularUser.MAX_VIDEOS_PER_DAY - watchedVideosAmount;
    }

//    public Integer getTotalPlaybacks(UserId userId) {
//        return playbackRepository.getTotalPlaybacksByUserId(userId);
//    }
//
//    public Integer getUniquePlaybacks(UserId userId) {
//        return playbackRepository.getTotalUniquePlaybacksByUserId(userId);
//    }

    public PlaybackStatsDto getPlaybackStatsOfUser(UserId userId) {
        Integer totalPlaybacks = playbackRepository.getTotalPlaybacksByUserId(userId);
        Integer uniqueTutorials = playbackRepository.getTotalUniquePlaybacksByUserId(userId);
        Integer likes = tutorialLikeService.getUserLikes(userId);
        return new PlaybackStatsDto(
                totalPlaybacks,
                uniqueTutorials,
                likes
        );
    }
}
