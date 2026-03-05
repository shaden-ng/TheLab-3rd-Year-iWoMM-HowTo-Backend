package backend.persistence.youtube;

import backend.domain.video.VideoChapter;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ChapterParser {

    private static final Pattern TIMESTAMP = Pattern.compile("(\\d{1,2}:\\d{2}(?::\\d{2})?)\\s+(.+)");

    public static List<VideoChapter> parse(String description) {
        List<VideoChapter> chapters = new ArrayList<>();
        if (description == null || description.isBlank()) return chapters;

        Matcher matcher = TIMESTAMP.matcher(description);

        while (matcher.find()) {
            String timeStr = matcher.group(1);
            String title = matcher.group(2);

            LocalTime startTime = parseToLocalTime(timeStr);

            // End time will be filled later if needed (or left null)
            chapters.add(new VideoChapter(title, startTime, null));
        }

        // Optional: calculate endTime for each chapter
        for (int i = 0; i < chapters.size() - 1; i++) {
            chapters.get(i).addEndTime(chapters.get(i + 1).getStartTime());
        }

        return chapters;
    }

    private static LocalTime parseToLocalTime(String timeStr) {
        String[] parts = timeStr.split(":");
        if (parts.length == 2) {
            int minutes = Integer.parseInt(parts[0]);
            int seconds = Integer.parseInt(parts[1]);
            return LocalTime.of(0, minutes, seconds);
        } else if (parts.length == 3) {
            int hours = Integer.parseInt(parts[0]);
            int minutes = Integer.parseInt(parts[1]);
            int seconds = Integer.parseInt(parts[2]);
            return LocalTime.of(hours, minutes, seconds);
        } else {
            return LocalTime.MIDNIGHT;
        }
    }
}