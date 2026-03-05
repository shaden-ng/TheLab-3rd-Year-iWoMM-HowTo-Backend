//package backend.application;
//
//import com.google.cloud.storage.BlobId;
//import com.google.cloud.storage.BlobInfo;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Service;
//import com.google.auth.oauth2.GoogleCredentials;
//import com.google.cloud.storage.Storage;
//import com.google.cloud.storage.StorageOptions;
//import org.springframework.web.multipart.MultipartFile;
//
//import java.io.FileInputStream;
//import java.io.IOException;
//import java.util.UUID;
//
//@Service
//public class GoogleStorageService {
//
//    private final Storage storage;
//    private final String bucketName;
//
//    public GoogleStorageService(
//            @Value("${google.application.credentials}") String credentialsPath,
//            @Value("${google.cloud.bucket-name}") String bucketName
//    ) throws IOException {
//
//        GoogleCredentials credentials = GoogleCredentials.fromStream(new FileInputStream(credentialsPath));
//
//        this.storage = StorageOptions.newBuilder()
//                .setCredentials(credentials)
//                .build()
//                .getService();
//
//        this.bucketName = bucketName;
//    }
//
//    public String uploadVideo(MultipartFile file) throws IOException {
//
//        String fileName = UUID.randomUUID() + "-" + file.getOriginalFilename();
//
//        BlobId blobId = BlobId.of(bucketName, fileName);
//
//        BlobInfo blobInfo = BlobInfo.newBuilder(blobId)
//                .setContentType(file.getContentType())
//                .build();
//
//        storage.create(blobInfo, file.getBytes());
//
//        return "https://storage.googleapis.com/" + bucketName + "/" + fileName;
//    }
//}