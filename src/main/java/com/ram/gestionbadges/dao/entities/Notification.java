package com.ram.gestionbadges.dao.entities;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "notifications")
public class Notification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String message;
    private String type;

    // CHANGEZ LE NOM DU CHAMP 'read' QUI EST UN MOT RÉSERVÉ
    @Column(name = "is_read")
    private boolean isRead;

    private LocalDateTime timestamp;
    private Long userId;

    // Constructeurs
    public Notification() {
        this.timestamp = LocalDateTime.now();
        this.isRead = false;
    }

    // Getters et setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    // CORRECTION: Changez le nom du getter/setter pour 'read'
    public boolean isRead() { return isRead; }
    public void setRead(boolean read) { isRead = read; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
}