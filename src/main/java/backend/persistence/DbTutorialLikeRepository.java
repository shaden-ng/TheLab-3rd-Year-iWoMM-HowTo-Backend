package backend.persistence;

import backend.domain.tutorial.TutorialId;
import backend.domain.tutorial.TutorialLike;
import backend.domain.tutorial.TutorialLikeRepository;
import backend.domain.user.UserId;
import backend.persistence.tutorial.JpaDomainTutorialLikeMapper;
import backend.persistence.tutorial.JpaTutorialLikeEntity;
import backend.persistence.tutorial.JpaTutorialLikeRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class DbTutorialLikeRepository implements TutorialLikeRepository {
    private final JpaTutorialLikeRepository jpaTutorialLikeRepository;
    private final JpaDomainTutorialLikeMapper jpaDomainTutorialLikeMapper;

    public DbTutorialLikeRepository(JpaTutorialLikeRepository jpaTutorialLikeRepository, JpaDomainTutorialLikeMapper jpaDomainTutorialLikeMapper) {
        this.jpaTutorialLikeRepository = jpaTutorialLikeRepository;
        this.jpaDomainTutorialLikeMapper = jpaDomainTutorialLikeMapper;
    }

    @Override
    public Optional<TutorialLike> getByTutorialIdAndUserId(TutorialId tutorialId, UserId userId) {
        return jpaTutorialLikeRepository.findByTutorialIdAndUserId(tutorialId.id(), userId.id()).map(jpaDomainTutorialLikeMapper::toDomain);
    }

    @Override
    public void delete(TutorialLike alreadyExists) {
            jpaTutorialLikeRepository.deleteById(alreadyExists.getId().id());
    }

    @Override
    public void save(TutorialLike like) {
        jpaTutorialLikeRepository.save(JpaTutorialLikeEntity.fromDomain(like));
    }

    @Override
    public List<TutorialLike> getAllByUserId(UserId userId) {
        return jpaTutorialLikeRepository.findByUserId(userId).stream().map(jpaDomainTutorialLikeMapper::toDomain).toList();
    }

    @Override
    public int countByTutorialId(TutorialId tutorialId) {
        return jpaTutorialLikeRepository.countByTutorialId(tutorialId.id());
    }

    @Override
    public int countByUserId(UserId userId) {
        return jpaTutorialLikeRepository.countByUserId(userId.id());
    }
}
