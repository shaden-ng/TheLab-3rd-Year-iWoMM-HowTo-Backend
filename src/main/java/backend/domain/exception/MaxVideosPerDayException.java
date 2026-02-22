package backend.domain.exception;

public class MaxVideosPerDayException extends RuntimeException {
    public MaxVideosPerDayException() {
        super("User has reached max videos per day");
    }
}
