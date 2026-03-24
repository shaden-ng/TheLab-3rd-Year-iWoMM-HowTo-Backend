package backend.api;

import backend.api.dto.SignedUrlDto;
import backend.application.GoogleStorageService;
import lombok.NonNull;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/googleStorage")
public class GoogleStorageController {

    private final GoogleStorageService googleStorageService;

    public GoogleStorageController(GoogleStorageService googleStorageService) {
        this.googleStorageService = googleStorageService;
    }

    @GetMapping("/signed-url")
    public ResponseEntity<@NonNull SignedUrlDto> getSignedUrl(@RequestParam String filename){
        return ResponseEntity.ok(googleStorageService.getSignedUrl(filename));
    }
}
