package com.example.mindmesh.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;

@Entity
public class KnowledgeGraphEntity {
    @Id
    private Long id;
    @NotBlank(message = "Title cannot be blank")
    private String title;
    private String description;
    private String domain;
    private LocalDateTime createdAt;
    private Long ownerId;

    public KnowledgeGraphEntity(LocalDateTime createdAt, String description, String domain, Long id, Long ownerId, String title) {
        this.createdAt = createdAt;
        this.description = description;
        this.domain = domain;
        this.id = id;
        this.ownerId = ownerId;
        this.title = title;
    }

    public KnowledgeGraphEntity() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDomain() {
        return domain;
    }

    public void setDomain(String domain) {
        this.domain = domain;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public Long getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
    }
}
