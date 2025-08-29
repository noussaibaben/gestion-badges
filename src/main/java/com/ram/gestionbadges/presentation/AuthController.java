package com.ram.gestionbadges.presentation;

import com.ram.gestionbadges.dao.entities.User;
import com.ram.gestionbadges.dao.repositories.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(UserRepository userRepository,
                          PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {

        // Récupère l'utilisateur
        User user = userRepository.findByNom(request.getUsername());

        if (user != null && passwordEncoder.matches(request.getPassword(), user.getPassword())) {

            // Convertit le rôle enum en String
            String role = user.getRole().name();

            // Renvoie username et role
            return ResponseEntity.ok(new LoginResponse(user.getNom(), role));
        }

        // Sinon, erreur 401
        return ResponseEntity.status(401).body("Nom d'utilisateur ou mot de passe incorrect");
    }
}

// Classe LoginRequest pour recevoir username et password
class LoginRequest {
    private String username;
    private String password;

    public String getUsername() { return username; }
    public String getPassword() { return password; }

    public void setUsername(String username) { this.username = username; }
    public void setPassword(String password) { this.password = password; }
}

// Classe LoginResponse pour renvoyer username et role
class LoginResponse {
    private String username;
    private String role;

    public LoginResponse(String username, String role) {
        this.username = username;
        this.role = role;
    }

    public String getUsername() { return username; }
    public String getRole() { return role; }
}
