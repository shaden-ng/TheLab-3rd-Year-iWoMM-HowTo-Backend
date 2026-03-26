package backend.application;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Map;

@Service
public class WakeWordService {

    private final RestClient restClient;

    public WakeWordService(RestClient restClient) {
        this.restClient = restClient;
    }

    public Map<String, Boolean> checkWakeWord() {
        try {
            Map<String, Boolean> response = restClient.get()
                    .uri("http://localhost:8082/wakeword") // change IP if needed
                    .retrieve()
                    .body(new ParameterizedTypeReference<>() {});

            if (response != null && Boolean.TRUE.equals(response.get("detected"))) {
                return Map.of("detected", true);
            }

            return Map.of("detected", false);

        } catch (Exception e) {
            e.printStackTrace();
            return Map.of("detected", false);
        }
    }

    public boolean resume() {
        try {
            restClient.post()
                    .uri("http://localhost:8082/resume-listening")
                    .retrieve()
                    .toBodilessEntity();

            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean pause() {
        try {
            restClient.post()
                    .uri("http://localhost:8082/pause-listening")
                    .retrieve()
                    .toBodilessEntity();

            return true;
        } catch (Exception e) {
            return false;
        }
    }
}