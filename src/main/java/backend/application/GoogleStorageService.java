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
import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Service
public class GoogleStorageService {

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

    public SignedUrlDto getSignedUrl(String fileName){

        String uniqueFileName = UUID.randomUUID() + "-" + fileName;

        BlobInfo blobInfo = BlobInfo.newBuilder(bucketName, uniqueFileName)
                .setContentType("video/mp4")
                .build();

        URL signedUrl = storage.signUrl(
                blobInfo,
                60, // expires in 60 minutes
                TimeUnit.MINUTES,
                Storage.SignUrlOption.httpMethod(HttpMethod.PUT),
                Storage.SignUrlOption.withContentType() // requires client to set correct Content-Type
        );

        String bucketUrl = "https://storage.googleapis.com/" + bucketName + "/" + uniqueFileName;

        return new SignedUrlDto(signedUrl.toString(), bucketUrl);
    }
}