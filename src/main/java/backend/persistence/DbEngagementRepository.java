package backend.persistence;

import backend.domain.tutorial.TutorialId;
import backend.domain.tutorial.Engagement;
import backend.domain.tutorial.EngagementRepository;
import backend.domain.user.UserId;
import backend.persistence.tutorial.JpaDomainEngagementMapper;
import backend.persistence.tutorial.JpaEngagementEntity;
import backend.persistence.tutorial.JpaEngagementRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class DbEngagementRepository implements EngagementRepository {
    private final JpaEngagementRepository jpaEngagementRepository;
    private final JpaDomainEngagementMapper jpaDomainEngagementMapper;

    public DbEngagementRepository(JpaEngagementRepository jpaEngagementRepository, JpaDomainEngagementMapper jpaDomainEngagementMapper) {
        this.jpaEngagementRepository = jpaEngagementRepository;
        this.jpaDomainEngagementMapper = jpaDomainEngagementMapper;
    }

    @Override
    public Optional<Engagement> getByTutorialIdAndUserId(TutorialId tutorialId, UserId userId) {
        return jpaEngagementRepository.findByTutorialIdAndUserId(tutorialId.id(), userId.id()).map(jpaDomainEngagementMapper::toDomain);
    }

    @Override
    public void delete(Engagement alreadyExists) {
            jpaEngagementRepository.deleteById(alreadyExists.getId().id());
    }

    @Override
    public void save(Engagement like) {
        jpaEngagementRepository.save(JpaEngagementEntity.fromDomain(like));
    }

    @Override
    public List<Engagement> getAllByUserId(UserId userId) {
        return jpaEngagementRepository.findByUserId(userId.id()).stream().map(jpaDomainEngagementMapper::toDomain).toList();
    }

    @Override
    public int countByTutorialId(TutorialId tutorialId) {
        return jpaEngagementRepository.countByTutorialId(tutorialId.id());
    }

    @Override
    public int countByUserId(UserId userId) {
        return jpaEngagementRepository.countByUserId(userId.id());
    }

    @Override
    public Integer getTotalPlaybacksByTutorialId(TutorialId tutorialId) {
        return this.jpaEngagementRepository.countByTutorialIdAndPlaybackIdIsNotNull(tutorialId.id());
    }
    //TODO remove when not needing
//    @Override
//    public void registerPlayback(TutorialId tId, UserId userId) {
//        JpaEngagementEntity playback = new JpaEngagementEntity(
//                UUID.randomUUID(),
//                tId.id(),
//                userId.id(),
//                UUID.randomUUID()        // playbackid
//        );
//
//        jpaEngagementRepository.save(playback);
//    }
}
