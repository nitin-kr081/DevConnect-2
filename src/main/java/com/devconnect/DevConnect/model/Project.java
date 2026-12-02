package com.devconnect.DevConnect.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

@Entity
@Table(name = "projects")
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long projectId;

    @Column(name = "project_title",
            nullable = false,
            length = 255)
    private String projectTitle;

    @Column(name = "project_description",
            nullable = false,
            length = 1000)
    private String projectDescription;

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(name = "project_skills",
                    joinColumns = @JoinColumn(name = "project_id"))
    @Column(name = "skill")
    private List<String> skills = new ArrayList<>();

    @Column(name = "project_owner_id",
            nullable = false)
    private Long projectOwnerId;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "git_hub_url")
    private String gitHubUrl;

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(name = "project_members",
                    joinColumns = @JoinColumn(name = "project_id"))
    @Column(name = "member_id")
    private List<Long> membersId = new ArrayList<>();

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    // Empty Constructor (No-arg constructor) --> Required by JPA
    public Project() {
        this.createdAt = LocalDateTime.now();
    }

    public Project(String projectTitle,
                   String projectDescription,
                   List<String> skills,
                   Long projectOwnerId,
                   String gitHubUrl,
                   List<Long> membersId) {

        this.projectTitle = projectTitle;
        this.projectDescription = projectDescription;
        setSkills(skills);
        this.projectOwnerId = projectOwnerId;
        this.gitHubUrl = gitHubUrl;
        setMembersId(membersId);
        this.createdAt = LocalDateTime.now();
    }

    // ─── Getters and Setters ─────────────────────────────────────

    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    public String getProjectTitle() {
        return projectTitle;
    }

    public void setProjectTitle(String projectTitle) {
        this.projectTitle = projectTitle;
    }

    public String getProjectDescription() {
        return projectDescription;
    }

    public void setProjectDescription(String projectDescription) {
        this.projectDescription = projectDescription;
    }

    public List<String> getSkills() {
        return skills;
    }

    public void setSkills(List<String> skills) {
        this.skills = skills == null
                ? new ArrayList<>()
                : new ArrayList<>(skills);
    }

    public Long getProjectOwnerId() {
        return projectOwnerId;
    }

    public void setProjectOwnerId(Long projectOwnerId) {
        this.projectOwnerId = projectOwnerId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public String getGitHubUrl() {
        return gitHubUrl;
    }

    public void setGitHubUrl(String gitHubUrl) {
        this.gitHubUrl = gitHubUrl;
    }

    public List<Long> getMembersId() {
        return membersId;
    }

    public void setMembersId(List<Long> membersId) {
        this.membersId = membersId == null
                ? new ArrayList<>()
                : new ArrayList<>(membersId);
    }
}