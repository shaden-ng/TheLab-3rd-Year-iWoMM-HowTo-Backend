package backend.application;

import backend.api.dto.AIResultsDto;
import backend.domain.tutorial.Tutorial;
import lombok.NonNull;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AIservice {

    private final RestClient restClient;

    public AIservice(@Qualifier("externalApi") RestClient restClient, RestClient restClient1) {
        this.restClient = restClient1;
    }


    public List<AIResultsDto> searchAI(String query) {
        try {
            return restClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .path("/search")
                            .queryParam("q", query)
                            .build())
                    .retrieve()
                    .body(new ParameterizedTypeReference<@NonNull List<AIResultsDto>>() {});
        } catch (Exception e) {
            throw new RuntimeException("Failed to fetch AI search results");
        }
    }

    public void indexVideo(String youtubeUrl, String title, String description) {
        RestTemplate restTemplate = new RestTemplate();

        String aiUrl = "http://localhost:8000/index-video";

        Map<String, String> body = new HashMap<>();
        body.put("url", youtubeUrl);
        body.put("title", title);
        body.put("description", description);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity< @NonNull Map<String, String>> request = new HttpEntity<>(body, headers);

        try {
            restTemplate.postForObject(aiUrl, request, String.class);
        } catch (Exception e) {
            System.out.println("AI indexing failed" + e.getMessage());
        }
    }
}
