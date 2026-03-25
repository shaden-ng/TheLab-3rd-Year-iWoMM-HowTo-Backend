package backend.application;

import backend.api.dto.*;
import backend.domain.exception.NotFoundException;
import backend.domain.exception.UserNotAllowedException;
import backend.domain.tutorial.*;
import backend.domain.user.User;
import backend.domain.user.UserId;
import backend.domain.user.roles.Creator;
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
    private final UserService userService;
    private final AIservice aiService;

    public TutorialService(TutorialRepository dbTutorialRepository, YouTubeClient youTubeClient, UserService userService, AIservice aiService) {
        this.dbTutorialRepository = dbTutorialRepository;
        this.youTubeClient = youTubeClient;
        this.userService = userService;
        this.aiService = aiService;
    }

    //helper method
    private String normalizeUrl(String url) {
        String clean = url.split("&")[0]; // remove params like &t=

        // ensure consistent domain
        if (clean.contains("youtube.com") && !clean.contains("www.youtube.com")) {
            clean = clean.replace("youtube.com", "www.youtube.com");
        }

        return clean;
    }

    public SearchResponseDto searchTutorials(String query) {
        List<AIResultsDto> aiResults = aiService.searchAI(query);

        if (aiResults.isEmpty()){
            return new SearchResponseDto(List.of(), null);
        }

        Set<Tutorial> tutorials = new LinkedHashSet<>();
        AIResultsDto rawAiResult = aiResults.getFirst();
        String aiUrl = normalizeUrl(rawAiResult.video());

        Tutorial aiTutorial = dbTutorialRepository.getTutorialByURL(aiUrl)
                .orElseThrow(() -> new NotFoundException("AI tutorial not found"));

        TutorialDto aiTutorialDto = TutorialDto.fromDomain(aiTutorial);

        if (aiResults.size() > 2) { // if ai result is more than 2 results (2 excluded) then use ai results
                for (AIResultsDto result : aiResults.subList(1, aiResults.size())) {
                    String url = normalizeUrl(result.video());
                    Optional<Tutorial> tutorial = dbTutorialRepository.getTutorialByURL(url);
                    tutorial.ifPresent(tutorials::add);
                }
            }
          else { // if ai result is 1 or 2 results then use a db search (contains in title and then by theme)
            Theme theme = dbTutorialRepository.getTutorialByURL(aiUrl).map(Tutorial::getTheme).orElse(null);
            List<Tutorial> tutorialsByTheme = dbTutorialRepository.getTutorialsByTheme(theme).orElse(Collections.emptyList());
            List<Tutorial> tutorialsByTitle = dbTutorialRepository.getTutorialsByTitle(query).orElse(Collections.emptyList());
            tutorials.addAll(tutorialsByTitle);
            tutorials.addAll(tutorialsByTheme);
        }

        List<TutorialDto> tutorialDtos = tutorials.stream().map(TutorialDto::fromDomain).toList();
        System.out.println("Found tutorials: " + tutorials.size());
        System.out.println("AI result: " + aiTutorialDto);
        return new SearchResponseDto(tutorialDtos, aiTutorialDto);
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

    public Tutorial addTutorial(UserId userId, NewTutorialDto dto) {
        User user = userService.getUser(userId).orElseThrow(() -> new NotFoundException("User Not Found With Id: " +  userId));
        Creator creator = user.as(Creator.class);

        if (creator == null) {
            throw new UserNotAllowedException("Failed to add Tutorial: User doesn't have Creator role");
        }

        // for yt video maybe null is fine but ai video chapters?
        Video video = new Video(dto.videoUrl(), new ArrayList<>()); // chapters are filled in later
        List<Material> materials = dto.materials().stream().map(MaterialDto::toDomain).toList();
        Theme theme = Theme.valueOf(dto.theme().toUpperCase());

        Tutorial tutorial = creator.postTutorial(user.getId(), dto.title(), dto.description(), video, theme, materials);

        dbTutorialRepository.saveTutorial(tutorial);

        //index video whenever it gets saved in backend database
        if (tutorial.getVideo() != null && tutorial.getVideo().getVideoUrl() != null) {
            aiService.indexVideo(tutorial.getVideo().getVideoUrl(), tutorial.getTitle(), tutorial.getDescription());
        }
        return tutorial;
    }

    public Tutorial getTutorial(TutorialId tutorialId) {
        return dbTutorialRepository.getTutorial(tutorialId).orElseThrow(() -> new NotFoundException("Tutorial Not Found With Id: " +  tutorialId));
    }

    public List<Tutorial> getTutorialsByCreator(UserId userId) {
        User user = userService.getUser(userId).orElseThrow(() -> new NotFoundException("User Not Found With Id: " +  userId));
        Creator creator = user.as(Creator.class);

        if (creator == null) {
            throw new UserNotAllowedException("Failed to Get Tutorials: User doesn't have Creator role");
        }

        return dbTutorialRepository.getAllTutorialsByCreator(userId).orElseThrow(() ->  new NotFoundException("Tutorials Not Found By Creator Id: " +  userId));
    }

    public List<Tutorial> getTutorialsByTheme(String theme) {
        try {
            return dbTutorialRepository
                    .getTutorialsByTheme(Theme.valueOf(theme.toUpperCase()))
                    .orElseThrow(() -> new NotFoundException("Tutorials Not Found By Theme: " + theme));
        } catch (IllegalArgumentException e) {
            throw new NotFoundException("Invalid theme: " + theme);
        }
    }
}
