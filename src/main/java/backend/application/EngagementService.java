package backend.application;

import backend.domain.exception.NotFoundException;
import backend.domain.tutorial.TutorialId;
import backend.domain.tutorial.Engagement;
import backend.domain.tutorial.EngagementId;
import backend.domain.tutorial.EngagementRepository;
import backend.domain.user.UserId;
import backend.domain.video.PlaybackId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Service
@Transactional
public class EngagementService {
    private final EngagementRepository engagementRepository;

    public EngagementService(EngagementRepository engagementRepository) {
        this.engagementRepository = engagementRepository;
    }

    public boolean toggleLike(TutorialId tutorialId, UserId userId) {
        Optional<Engagement> alreadyExists = engagementRepository.getByTutorialIdAndUserId(tutorialId, userId);

        if (alreadyExists.isPresent()) {
            //extract value otherwise alreadyExists is just optional
            engagementRepository.delete(alreadyExists.get());
            return false;
        }

        Engagement like =new Engagement(
                new EngagementId(UUID.randomUUID()),
                tutorialId,
                userId
        );

        engagementRepository.save(like);
        return true;
    }
    public boolean isLiked(TutorialId tutorialId, UserId userId) {
        return engagementRepository.getByTutorialIdAndUserId(tutorialId, userId).isPresent();
    }
    public int getUserLikes(UserId userId) {
        return engagementRepository.countByUserId(userId);
    }
    //this gets amount of likes per tutorial
    public int getTutorialLikes(TutorialId tutorialId) {
        return engagementRepository.countByTutorialId(tutorialId);
    }
    public Engagement getByTutorialIdAndUserId(TutorialId tutorialId, UserId userId) {
        return this.engagementRepository.getByTutorialIdAndUserId(tutorialId, userId).orElseThrow(() -> new NotFoundException("Tutorial like not found"));
    }
    public int getTotalPlaybacksByTutorialId(TutorialId tutorialId){
        return engagementRepository.getTotalPlaybacksByTutorialId(tutorialId);
    }
//TODO remove when i dont got time to fix it

//    public void registerPlayback(TutorialId tId, UserId userId) {
//        engagementRepository.registerPlayback(tId, userId);
//    }
}
