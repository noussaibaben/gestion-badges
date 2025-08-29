package com.ram.gestionbadges.metier;

import com.ram.gestionbadges.dao.entities.Request;
import com.ram.gestionbadges.dao.entities.User;
import com.ram.gestionbadges.dao.repositories.RequestRepository;
import com.ram.gestionbadges.dao.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RequestService {

    @Autowired
    private RequestRepository requestRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private NotificationService notificationService;

    public List<Request> getRequestsByUser(Long userId) {
        return requestRepository.findByUserId(userId);
    }

    public List<Request> getAllRequests() {
        return requestRepository.findAll();
    }

    public Request updateRequestStatus(Long requestId, String statut) {
        Request request = requestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Request not found"));

        String previousStatus = request.getStatut();
        request.setStatut(statut);
        Request updatedRequest = requestRepository.save(request);

        // Notification de changement de statut
        if (!previousStatus.equals(statut)) {
            if ("APPROUVEE".equals(statut)) {
                notificationService.notifyDemandApproved(
                        request.getUser().getId(),
                        request.getType()
                );
            } else if ("REJETEE".equals(statut)) {
                notificationService.notifyDemandRejected(
                        request.getUser().getId(),
                        request.getType()
                );
            }
        }

        return updatedRequest;
    }

    public void updateStatus(Long id, String statut) {
        Request req = requestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Demande introuvable"));

        String previousStatus = req.getStatut();
        req.setStatut(statut);
        requestRepository.save(req);

        // Notification de changement de statut
        if (!previousStatus.equals(statut)) {
            if ("APPROUVEE".equals(statut)) {
                notificationService.notifyDemandApproved(
                        req.getUser().getId(),
                        req.getType()
                );
            } else if ("REJETEE".equals(statut)) {
                notificationService.notifyDemandRejected(
                        req.getUser().getId(),
                        req.getType()
                );
            }
        }
    }

    public Request createRequest(Request request) {
        Request savedRequest = requestRepository.save(request);

        // Notification de nouvelle demande
        notificationService.notifyNewDemand(
                request.getUser().getId(),
                request.getType()
        );

        return savedRequest;
    }

    public Request submitRequest(Long userId, Request request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));

        request.setUser(user);

        if (request.getStatut() == null) {
            request.setStatut("EN_ATTENTE");
        }

        if (request.getType() == null) {
            throw new RuntimeException("Le type de demande doit être renseigné");
        }

        Request savedRequest = requestRepository.save(request);

        // Notification de nouvelle demande
        notificationService.notifyNewDemand(
                userId,
                request.getType()
        );

        return savedRequest;
    }
}