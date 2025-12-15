package sid.org.userservice.controller;

import sid.org.userservice.dto.UserDTO;
import sid.org.userservice.entities.User;
import sid.org.userservice.feign.EventRestClient;
import sid.org.userservice.repository.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserRepository userRepository;
    private final EventRestClient eventRestClient;
    private final PasswordEncoder passwordEncoder;

    public UserController(UserRepository userRepository,
                          EventRestClient eventRestClient,
                          PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.eventRestClient = eventRestClient;
        this.passwordEncoder = passwordEncoder;
    }

    // 🔐 1. Tous les users (SANS mot de passe)
    @GetMapping
    public List<UserDTO> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    // 🔐 2. User par ID + events de son club
    @GetMapping("/{id}")
    public Map<String, Object> getUser(@PathVariable Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<Map<String, Object>> events =
                eventRestClient.getEventsByClub(user.getClubId());

        Map<String, Object> response = new HashMap<>();
        response.put("user", toDTO(user)); // 🔥 DTO uniquement
        response.put("events", events);

        return response;
    }

    // 🔐 3. Utilisateur connecté (JWT → username)
    @GetMapping("/me")
    public UserDTO getCurrentUser() {

        String username = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return toDTO(user);
    }

    // 🔓 4. Créer un user (mot de passe HASHÉ)
    @PostMapping
    public UserDTO save(@RequestBody User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        User saved = userRepository.save(user);
        return toDTO(saved);
    }

    // 🔁 Mapper Entity → DTO (sécurité)
    private UserDTO toDTO(User u) {
        return new UserDTO(
                u.getId(),
                u.getUsername(),
                u.getEmail(),
                u.getRole(),
                u.getClubId()
        );
    }
}
