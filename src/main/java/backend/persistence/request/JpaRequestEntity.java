package backend.persistence.request;

import backend.domain.request.Request;
import backend.domain.request.RequestId;
import backend.domain.request.RequestType;
import backend.domain.user.UserId;
import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Getter
@Table(name = "requests")
@AllArgsConstructor
@NoArgsConstructor
public class JpaRequestEntity {
    @Id
    private UUID id;
    @Enumerated(EnumType.STRING)
    private RequestType requestType;
    private UUID userId;
    @Nullable
    private UUID approvedBy;

    public static JpaRequestEntity fromDomain(Request request) {
        return new JpaRequestEntity(
                request.getId().id(),
                request.getRequestType(),
                request.getUserId().id(),
                request.getApprovedBy() != null ? request.getApprovedBy().id() : null
        );
    }

    public Request toDomain() {
        return new Request(
                new RequestId(id),
                requestType,
                new UserId(userId),
                approvedBy != null ? new UserId(approvedBy) : null
        );
    }
}
