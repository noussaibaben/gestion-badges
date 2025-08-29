package com.ram.gestionbadges.presentation;

import com.ram.gestionbadges.dao.entities.User;
import com.ram.gestionbadges.metier.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:3000")
@Validated
public class UserController {

    private static final Logger logger = LoggerFactory.getLogger(UserController.class);

    @Autowired
    private UserService userService;

    // GET /api/users
    @GetMapping
    public List<User> getAllUsers() {
        return userService.findAllActiveUsers();
    }

    // GET /api/users/{id}
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        return userService.getUserById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/users
    @PostMapping(consumes ="APPLICATION/JSON")
    public ResponseEntity<User> saveUser( @RequestBody User user) {
        User savedUser = userService.saveUser(user);
        logger.info("User created with id {}", savedUser.getId());
        return ResponseEntity.ok(savedUser);
    }

    // DELETE (soft delete) /api/users/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        try {
            userService.softDeleteUser(id);
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            logger.warn("Delete failed for user id {}: {}", id, e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    // PUT /api/users/{id}
    @PutMapping( "/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id,  @RequestBody User updatedUser) {
        return userService.getUserById(id).map(existingUser -> {
            existingUser.setNom(updatedUser.getNom());
            existingUser.setPrenom(updatedUser.getPrenom());
            existingUser.setEmail(updatedUser.getEmail());
            existingUser.setRole(updatedUser.getRole());
            existingUser.setStatut(updatedUser.getStatut());

            User savedUser = userService.saveUser(existingUser);
            logger.info("User updated with id {}", savedUser.getId());
            return ResponseEntity.ok(savedUser);
        }).orElse(ResponseEntity.notFound().build());
    }

    // Recherche users
    @GetMapping("/search")
    public ResponseEntity<List<User>> searchUsers(@RequestParam("keyword") String keyword) {
        logger.info("Searching users with keyword: {}", keyword);
        List<User> users = userService.searchUsersByAnyField(keyword);
        logger.info("Found {} users", users.size());
        return ResponseEntity.ok(users);
    }

    // Test endpoint
    @GetMapping("/test")
    public ResponseEntity<String> test() {
        return ResponseEntity.ok("Backend fonctionne !");
    }

}
