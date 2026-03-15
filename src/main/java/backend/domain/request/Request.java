package backend.domain.request;

import backend.domain.user.UserId;
import lombok.AllArgsConstructor;
import lombok.Getter;


@Getter
@AllArgsConstructor
public class Request {
    private RequestId id;
    private RequestType requestType;
    private UserId userId;
    private UserId approvedBy;

    public void approve(UserId adminUserId){
        this.approvedBy = adminUserId;
    }
}