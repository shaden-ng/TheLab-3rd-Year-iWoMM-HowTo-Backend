package backend.api;

import org.springframework.web.bind.annotation.GetMapping;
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
            URL url = new URL("http://localhost:8000/wakeword");
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");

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
}
