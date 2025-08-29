package com.ram.gestionbadges.presentation;

import com.ram.gestionbadges.dao.entities.Request;
import com.ram.gestionbadges.metier.RequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000")
public class RequestController {

    @Autowired
    private RequestService requestService;

    @PostMapping("/users/{userId}/requests")
    public ResponseEntity<Request> submitRequest(
            @PathVariable Long userId,
            @RequestBody Request request) {
        try {
            Request savedRequest = requestService.submitRequest(userId, request);
            return ResponseEntity.ok(savedRequest);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(null);
        }
    }

    // Récupérer toutes les demandes d’un utilisateur
    @GetMapping("/users/{userId}/requests")
    public ResponseEntity<List<Request>> getRequestsByUser(@PathVariable Long userId) {
        try {
            List<Request> requests = requestService.getRequestsByUser(userId);
            return ResponseEntity.ok(requests);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // Récupérer toutes les demandes
    @GetMapping("/requests")
    public List<Request> getAllRequests() {
        return requestService.getAllRequests();
    }

    // Mettre à jour le statut d’une demande
    @PutMapping("/requests/{requestId}/status")
    public ResponseEntity<Request> updateRequestStatus(
            @PathVariable Long requestId,
            @RequestParam String statut) {
        try {
            Request updatedRequest = requestService.updateRequestStatus(requestId, statut);
            return ResponseEntity.ok(updatedRequest);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/requests/{id}/approve")
    public ResponseEntity<Void> approveRequest(@PathVariable Long id) {
        requestService.updateStatus(id, "APPROUVÉ");
        return ResponseEntity.ok().build();
    }

    @PutMapping("/requests/{id}/reject")
    public ResponseEntity<Void> rejectRequest(@PathVariable Long id) {
        requestService.updateStatus(id, "REFUSÉ");
        return ResponseEntity.ok().build();
    }

    // ✅ Création d'une demande générique
    @PostMapping("/requests")
    public Request createRequest(@RequestBody Request request) {
        return requestService.createRequest(request);
    }
}
