package backend.application;

import backend.api.dto.SignedUrlDto;
import com.google.cloud.storage.BlobInfo;
import com.google.cloud.storage.HttpMethod;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.storage.Storage;
import com.google.cloud.storage.StorageOptions;

import java.io.IOException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Service
public class GoogleStorageService {
    // Only standard images + MP4
    private static final Map<String, String> EXT_TO_MIME = Map.ofEntries(
            Map.entry("jpg", "image/jpeg"),
            Map.entry("jpeg", "image/jpeg"),
            Map.entry("png", "image/png"),
            Map.entry("mp4", "video/mp4")
    );

    private final Storage storage;
    private final String bucketName;


    public GoogleStorageService(
            @Value("${google.application.credentials}") String credentialsPath,
            @Value("${google.cloud.bucket-name}") String bucketName
    ) throws IOException {

        GoogleCredentials credentials = GoogleCredentials.fromStream(new ClassPathResource(credentialsPath).getInputStream());

        this.storage = StorageOptions.newBuilder()
                .setCredentials(credentials)
                .build()
                .getService();

        this.bucketName = bucketName;
    }

        public SignedUrlDto getSignedUrl(String fileName) {
        String extension = "";
        int i = fileName.lastIndexOf('.');
        if (i > 0) extension = fileName.substring(i + 1).toLowerCase();

        String contentType = EXT_TO_MIME.getOrDefault(extension, "application/octet-stream");

        return createSignedUrl(fileName, contentType);
    }

    // Private helper
    private SignedUrlDto createSignedUrl(String fileName, String contentType) {
        String uniqueFileName = UUID.randomUUID() + "-" + fileName;

        BlobInfo blobInfo = BlobInfo.newBuilder(bucketName, uniqueFileName)
                .setContentType(contentType)
                .build();

        URL signedUrl = storage.signUrl(
                blobInfo,
                60, // expires in 60 minutes
                TimeUnit.MINUTES,
                Storage.SignUrlOption.httpMethod(HttpMethod.PUT),
                Storage.SignUrlOption.withContentType()
        );

        String bucketUrl = "https://storage.googleapis.com/" + bucketName + "/" + uniqueFileName;

        return new SignedUrlDto(signedUrl.toString(), bucketUrl);
    }
}