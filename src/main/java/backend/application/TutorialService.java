package backend.application;

import backend.api.dto.SignedUrlDto;
import backend.domain.exception.NotFoundException;
import backend.domain.tutorial.Theme;
import backend.domain.tutorial.Tutorial;
import backend.domain.tutorial.TutorialId;
import backend.domain.tutorial.TutorialRepository;
import backend.domain.user.UserId;
import backend.domain.video.Video;
import backend.domain.video.VideoChapter;
import backend.persistence.youtube.YouTubeClient;
import backend.persistence.youtube.YouTubeVideoDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.LocalTime;
import java.util.*;

@Service
@Transactional
public class TutorialService {

    private final TutorialRepository dbTutorialRepository;
    private final YouTubeClient youTubeClient;
//    private final UserService userService;
    private final GoogleStorageService googleStorageService;

    public TutorialService(TutorialRepository dbTutorialRepository, YouTubeClient youTubeClient, GoogleStorageService googleStorageService) {
        this.dbTutorialRepository = dbTutorialRepository;
        this.youTubeClient = youTubeClient;
//        this.userService = userService;
        this.googleStorageService = googleStorageService;
    }

    public List<Tutorial> searchTutorials(String title) {
        return dbTutorialRepository.searchTutorials(title);
    }

    public List<VideoChapter> getVideoChapters(TutorialId tutorialId) {
        Tutorial tutorial = dbTutorialRepository.getTutorial(tutorialId).orElseThrow(() -> new NotFoundException("Tutorial Not Found With Id: " +  tutorialId));
        Video video = tutorial.getVideo();

        //check if chapters are already filled
        if (!video.getChapters().isEmpty()) return video.getChapters();

        if (video.isYoutubeVideo()) {
            //do something else when it doesn't have chapters or is a custom video
            String youtubeId = tutorial.getVideo().getYoutubeId();
            YouTubeVideoDetails details = youTubeClient.getVideoDetails(youtubeId);

            List<VideoChapter> fetchedChapters = details.chapters();
            Duration videoDuration = details.videoDuration();

            for (VideoChapter chapter : fetchedChapters) {
                if(chapter.getEndTime() == null){
                    chapter.addEndTime(videoDurationToLocalTime(videoDuration));
                }
            }
            video.getChapters().addAll(fetchedChapters);
        } else { //do something else when it is a custom video -> TODO AI segments
            return List.of();
        }

        dbTutorialRepository.saveTutorial(tutorial);
        return video.getChapters();
    }

    private LocalTime videoDurationToLocalTime(Duration duration) {
        long seconds = duration.getSeconds();
        int hours = (int) (seconds / 3600);
        int minutes = (int) ((seconds % 3600) / 60);
        int secs = (int) (seconds % 60);
        return LocalTime.of(hours, minutes, secs);
    }

    public List<Theme> getAllThemes() {
        return Arrays.asList(Theme.values());
    }

    public SignedUrlDto getSignedUrl(UserId userId, String filename) { //TODO link to user
        return googleStorageService.getSignedUrl(filename);
    }
}
