package backend.application;

import backend.domain.exception.NotFoundException;
import backend.domain.tutorial.TutorialId;
import backend.domain.tutorial.TutorialLike;
import backend.domain.tutorial.TutorialLikeId;
import backend.domain.tutorial.TutorialLikeRepository;
import backend.domain.user.UserId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Service
@Transactional
public class TutorialLikeService {
    private final TutorialLikeRepository tutorialLikeRepository;

    public TutorialLikeService(TutorialLikeRepository tutorialLikeRepository) {
        this.tutorialLikeRepository = tutorialLikeRepository;
    }

    public boolean toggleLike(TutorialId tutorialId, UserId userId) {
        Optional<TutorialLike> alreadyExists = tutorialLikeRepository.getByTutorialIdAndUserId(tutorialId, userId);

        if (alreadyExists.isPresent()) {
            //extract value otherwise alreadyExists is just optional
            tutorialLikeRepository.delete(alreadyExists.get());
            return false;
        }

        TutorialLike like =new TutorialLike(
                new TutorialLikeId(UUID.randomUUID()),
                tutorialId,
                userId
        );

        tutorialLikeRepository.save(like);
        return true;
    }
    public boolean isLiked(TutorialId tutorialId, UserId userId) {
        return tutorialLikeRepository.getByTutorialIdAndUserId(tutorialId, userId).isPresent();
    }
    public int getUserLikes(UserId userId) {
        return tutorialLikeRepository.countByUserId(userId);
    }
    //this gets amount of likes per tutorial
    //TODO implement frontend logic to show likes per tutorial
    public int getTutorialLikes(TutorialId tutorialId) {
        return tutorialLikeRepository.countByTutorialId(tutorialId);
    }
    public TutorialLike getByTutorialIdAndUserId(TutorialId tutorialId, UserId userId) {
        return this.tutorialLikeRepository.getByTutorialIdAndUserId(tutorialId, userId).orElseThrow(() -> new NotFoundException("Tutorial like not found"));
    }
}
