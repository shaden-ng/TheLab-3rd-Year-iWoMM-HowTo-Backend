package backend.config;

import com.google.api.client.util.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class ExternalAiConfig {
    @Bean("externalApi")
    RestClient externalApiRestTemplate(){
        return RestClient.builder()
                .baseUrl("http://localhost:8000")
                .build();
    }
}
