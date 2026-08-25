package ThreatLens.controller;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final List<UserDTO> users = new ArrayList<>();

    @PostMapping
    public UserDTO createUser(@RequestParam String username,
                              @RequestParam String email,
                              @RequestParam String password,
                              @RequestParam String role) {

        UserDTO user = new UserDTO(username, email, password, role);
        users.add(user);
        return user;
    }

    @GetMapping
    public List<UserDTO> getUsers() {
        return users;
    }

    public static class UserDTO {
        public String username;
        public String email;
        public String password;
        public String role;

        public UserDTO(String username, String email, String password, String role) {
            this.username = username;
            this.email = email;
            this.password = password;
            this.role = role;
        }
    }
}