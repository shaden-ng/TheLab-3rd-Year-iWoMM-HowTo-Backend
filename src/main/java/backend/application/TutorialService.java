package backend.application;

import backend.domain.exception.NotFoundException;
import backend.domain.tutorial.Tutorial;
import backend.domain.tutorial.TutorialId;
import backend.domain.tutorial.TutorialRepository;
import backend.domain.video.Video;
import backend.domain.video.VideoChapter;
import backend.persistence.youtube.YouTubeClient;
import backend.persistence.youtube.YouTubeVideoDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.LocalTime;
import java.util.List;

@Service
@Transactional
public class TutorialService {

    private final TutorialRepository dbTutorialRepository;
    private final YouTubeClient youTubeClient;

    public TutorialService(TutorialRepository dbTutorialRepository, YouTubeClient youTubeClient) {
        this.dbTutorialRepository = dbTutorialRepository;
        this.youTubeClient = youTubeClient;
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
}
