package ThreatLens.service;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class UserService {

    private final List<UserDTO> users = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong();

    public UserDTO createUser(String username, String email, String password, String role) {

        UserDTO user = new UserDTO(
                idCounter.incrementAndGet(),
                username,
                email,
                password,
                role
        );

        users.add(user);
        return user;
    }

    public List<UserDTO> getAllUsers() {
        return users;
    }

    public UserDTO getById(Long id) {
        return users.stream()
                .filter(u -> u.id.equals(id))
                .findFirst()
                .orElse(null);
    }

    public static class UserDTO {
        public Long id;
        public String username;
        public String email;
        public String password;
        public String role;

        public UserDTO(Long id, String username, String email, String password, String role) {
            this.id = id;
            this.username = username;
            this.email = email;
            this.password = password;
            this.role = role;
        }
    }
}