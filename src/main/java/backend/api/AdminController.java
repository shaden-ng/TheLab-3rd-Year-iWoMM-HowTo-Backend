package backend.api;

import backend.application.AdminService;
import backend.application.UserService;
import backend.domain.request.Request;
import backend.domain.user.UserId;
import lombok.NonNull;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @PostMapping("/request/accept/{id}/{type}")
    public ResponseEntity<@NonNull Request> acceptRequest(@AuthenticationPrincipal Jwt jwt,@PathVariable String id, @PathVariable String type) {
        UserId adminId = new UserId(UUID.fromString(jwt.getSubject()));
        Request request = adminService.acceptRequest(adminId, id, type);
        return ResponseEntity.ok(request);
    }
}
