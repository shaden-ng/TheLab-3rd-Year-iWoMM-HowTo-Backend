    package backend.application;

    import backend.domain.exception.NotFoundException;
    import backend.domain.request.Request;
    import backend.domain.request.RequestId;
    import backend.domain.request.RequestType;
    import backend.domain.user.User;
    import backend.domain.user.UserId;
    import backend.domain.user.UserRepository;
    import org.springframework.stereotype.Service;
    import org.springframework.transaction.annotation.Transactional;

    import java.util.Optional;
    import java.util.UUID;

    @Service
    @Transactional
    public class UserService {
        private final UserRepository userRepository;
        private final RequestService requestService;

        public UserService(UserRepository userRepository, RequestService requestService) {
            this.userRepository = userRepository;
            this.requestService = requestService;
        }

        public Optional<User> getUser(UserId userId) {
            return this.userRepository.getUser(userId);
        }

        public User saveUser(User user) {
            userRepository.save(user);
            return user;
        }

        public void updateProfile(UserId userId, String username, String profilePictureUrl) {
            User user = userRepository.getUser(userId)
                    .orElseThrow(() -> new NotFoundException("User not found"));

            if (username != null) {
                user.updateUsername(username);
            }

            if (profilePictureUrl != null) {
                user.updateProfilePicture(profilePictureUrl);
            }

            userRepository.save(user);
        }

        public void sendRequest(UserId userId, String type) {
            if (isNotValidRequestType(type)) {
                throw new NotFoundException("RequestType Not Found With Name: " + type);
            }

            RequestType requestType = RequestType.valueOf(type.toUpperCase());
            Request request = new Request(new RequestId(UUID.randomUUID()), requestType, userId, null);
            requestService.saveRequest(request);
        }

        public boolean isNotValidRequestType(String type) { //public so can reuse in admin service
            for (RequestType rt : RequestType.values()) {
                if (rt.name().equalsIgnoreCase(type)) {
                    return false;
                }
            }
            return true;
        }
    }
