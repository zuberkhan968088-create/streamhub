package streamhub;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(

            @RequestParam String name,
            @RequestParam String channelName,
            @RequestParam String email,
            @RequestParam String password) {

        User user = new User();

        user.setName(name);
        user.setChannelName(channelName);
        user.setEmail(email);
        user.setPassword(password);

        userRepository.save(user);

        return ResponseEntity.ok(
                "User Registered Successfully"
        );
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(

            @RequestParam String email,
            @RequestParam String password) {

        User user =
                userRepository
                        .findByEmail(email)
                        .orElse(null);

        if (user == null) {

            return ResponseEntity.ok(
                    "User Not Found"
            );
        }

        if (!user.getPassword().equals(password)) {

            return ResponseEntity.ok(
                    "Wrong Password"
            );
        }

        return ResponseEntity.ok(
                "Login Successful"
        );
    }
}