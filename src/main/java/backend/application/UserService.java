package backend.application;

import backend.api.dto.UserStatsDto;
import backend.domain.user.User;
import backend.domain.user.UserId;
import backend.domain.user.UserRepository;
import backend.domain.video.Playback;
import backend.domain.video.PlaybackRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class UserService {
    private final UserRepository userRepository;
    private final PlaybackRepository playbackRepository;

    public UserService(UserRepository userRepository, PlaybackRepository playbackRepository) {
        this.userRepository = userRepository;
        this.playbackRepository = playbackRepository;
    }

    public Optional<User> getUser(UserId userId) {
        return this.userRepository.getUser(userId);
    }

    public User addUser(User user) {
        this.userRepository.save(user);
        return user;
    }

    public UserStatsDto getUserStats(UserId userId) {
        List<Playback> userPlaybacks =
                Optional.ofNullable(playbackRepository.findByUserId(userId))
                        .orElse(List.of());


        int totalPlaybacks = userPlaybacks.size();

        int uniqueTutorials = (int) userPlaybacks.stream()
                .map(Playback::getTutorialId)
                .distinct()
                .count();

        long totalWatchMinutes = userPlaybacks.stream()
                .mapToLong(playback ->
                        Duration.between(
                                playback.getStartTime(),
                                playback.getEndTime()
                        ).toMinutes()
                )
                .sum();

        return new UserStatsDto(
                totalPlaybacks,
                uniqueTutorials,
                totalWatchMinutes
        );
    }
}
