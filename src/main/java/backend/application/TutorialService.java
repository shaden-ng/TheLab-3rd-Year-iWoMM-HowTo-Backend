package backend.application;

import backend.domain.exception.NotFoundException;
import backend.domain.tutorial.Tutorial;
import backend.domain.tutorial.TutorialId;
import backend.domain.tutorial.TutorialRepository;
import backend.domain.video.VideoChapter;
import backend.persistence.youtube.YouTubeClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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

        if (tutorial.getVideo().isYoutubeVideo()){
            String youtubeId = tutorial.getVideo().getYoutubeId();
            return youTubeClient.getVideoChapters(youtubeId);
        }

        // Return empty list if not a YouTube video TODO AI segments
        return List.of();
    }
}
