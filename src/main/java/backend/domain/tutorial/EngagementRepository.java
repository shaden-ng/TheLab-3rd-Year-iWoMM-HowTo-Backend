package backend.domain.tutorial;

import backend.domain.user.UserId;
import backend.domain.video.PlaybackId;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EngagementRepository {
    //to know if cuurent usr liked current tutorial
    Optional<Engagement> getByTutorialIdAndUserId(TutorialId tutorialId, UserId userId);
    void delete(Engagement alreadyExists);
    void save(Engagement like);
    //to let user toggle like
    List<Engagement> getAllByUserId(UserId userId);
    int countByTutorialId(TutorialId tutorialId);
    int countByUserId(UserId userId);
    Integer getTotalPlaybacksByTutorialId(TutorialId tutorialId);
    //TODO remove when not using

    //void registerPlayback(TutorialId tId, UserId userId);
}
