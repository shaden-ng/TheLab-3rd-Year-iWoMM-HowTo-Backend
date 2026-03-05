package backend.domain.video;

import backend.domain.tutorial.TutorialId;
import backend.domain.user.UserId;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface PlaybackRepository {

    void save(Playback playback);
    Optional<Playback> findByUserIdAndTutorialIdAndDate(UserId userId, TutorialId tutorialId, LocalDate date);
    int countByUserIdAndDate(UserId userId, LocalDate date);
    Integer getTotalPlaybacksByUserId(UserId userId);
    Integer getTotalUniquePlaybacksByUserId(UserId userId);
}
