package backend.domain.tutorial;

import backend.domain.user.UserId;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TutorialLikeRepository {
    //to know if cuurent usr liked current tutorial
    Optional<TutorialLike> getByTutorialIdAndUserId(TutorialId tutorialId, UserId userId);
    void delete(TutorialLike alreadyExists);
    void save(TutorialLike like);
    //to let user toggle like
    List<TutorialLike> getAllByUserId(UserId userId);
    int countByTutorialId(TutorialId tutorialId);
    int countByUserId(UserId userId);

}
