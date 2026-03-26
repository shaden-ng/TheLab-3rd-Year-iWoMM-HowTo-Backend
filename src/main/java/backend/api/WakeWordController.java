package backend.api;

import backend.application.WakeWordService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class WakeWordController {
WakeWordService wakeWordService;

    public WakeWordController(WakeWordService wakeWordService) {
        this.wakeWordService = wakeWordService;
    }

    @GetMapping("/wakeword")
    public Map<String, Boolean> checkWakeWord() {
        return wakeWordService.checkWakeWord();
    }

    @PostMapping("/resume")
    public Map<String, Boolean> resumeWakeWord() {
        boolean success = wakeWordService.resume();
        return Map.of("success", success);
    }

    @PostMapping("/pause")
    public Map<String, Boolean> pauseListening() {
        boolean success = wakeWordService.pause();
        return Map.of("success", success);
    }
}
