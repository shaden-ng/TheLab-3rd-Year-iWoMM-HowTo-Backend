package backend.persistence;

import backend.domain.tutorial.TutorialId;
import backend.domain.user.UserId;
import backend.domain.video.Playback;
import backend.domain.video.PlaybackRepository;
import backend.persistence.video.JpaPlaybackEntity;
import backend.persistence.video.JpaPlaybackRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public class DbPlaybackRepository implements PlaybackRepository {
    private final JpaPlaybackRepository jpaPlaybackRepository;

    public DbPlaybackRepository(JpaPlaybackRepository jpaPlaybackRepository) {
        this.jpaPlaybackRepository = jpaPlaybackRepository;
    }

    @Override
    public void save(Playback playback) {
        JpaPlaybackEntity jpaPlaybackEntity = JpaPlaybackEntity.fromDomain(playback);
        this.jpaPlaybackRepository.save(jpaPlaybackEntity);
    }

    @Override
    public Optional<Playback> findByUserIdAndTutorialIdAndDate(UserId userId, TutorialId tutorialId, LocalDate date) {
        return this.jpaPlaybackRepository.getByUserIdAndTutorialIdAndDate(userId.id(), tutorialId.id(), date).map(JpaPlaybackEntity::toDomain);
    }

    @Override
    public int countByUserIdAndDate(UserId userId, LocalDate date) {
        return this.jpaPlaybackRepository.getByUserIdAndDate(userId.id(), date).size();
    }

    @Override
    public Integer getTotalPlaybacksByUserId(UserId userId) {
        return this.jpaPlaybackRepository.countByUserId(userId.id());
    }

    @Override
    public Integer getTotalUniquePlaybacksByUserId(UserId userId) {
        return jpaPlaybackRepository.countDistinctByUserId(userId.id());
    }


}
