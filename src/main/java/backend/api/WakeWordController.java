package backend.api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class WakeWordController {

    @GetMapping("/wakeword")
    public Map<String, Boolean> checkWakeWord() {
        try {
            URL url = new URL("http://localhost:8082/wakeword"); ///todo change to your ip
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");

            connection.setConnectTimeout(2000);
            connection.setReadTimeout(2000);

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(connection.getInputStream())
            );

            String response = reader.readLine();
            reader.close();

            boolean detected = response.contains("true");
            return Map.of("detected", detected);
        } catch (Exception e) {
            e.printStackTrace();
            return Map.of("detected", false);
        }
    }

    @PostMapping("/resume")
    public Map<String, Boolean> resumeWakeWord() {
        try {
            URL url = new URL("http://localhost:8082/resume-listening");
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("POST");
            connection.getResponseCode(); // actually send the request
            return Map.of("success", true);
        } catch (Exception e) {
            e.printStackTrace();
            return Map.of("success", false);
        }
    }

    @PostMapping("/pause")
    public Map<String, Boolean> pauseListening() {
        try {
            URL url = new URL("http://localhost:8082/pause-listening");
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("POST");
            connection.getResponseCode(); // actually send the request
            return Map.of("success", true);
        } catch (Exception e) {
            e.printStackTrace();
            return Map.of("success", false);
        }
    }
}
