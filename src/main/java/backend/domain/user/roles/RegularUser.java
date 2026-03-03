package backend.domain.user.roles;

import backend.domain.exception.MaxVideosPerDayException;
import backend.domain.user.Role;
import backend.domain.user.UserId;
import backend.domain.video.PlaybackRepository;

import java.time.LocalDate;

public class RegularUser extends Role {
    public final static int MAX_VIDEOS_PER_DAY = 3;

    @Override
    public void checkCanStartPlayback(UserId userId, PlaybackRepository playbackRepository){
        LocalDate today = LocalDate.now();
        int countToday = playbackRepository.countByUserIdAndDate(userId, today);

        if (countToday >= MAX_VIDEOS_PER_DAY) {
            throw new MaxVideosPerDayException();
        }
    }
}