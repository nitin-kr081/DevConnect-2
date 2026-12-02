
package com.devconnect.DevConnect.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

import com.devconnect.DevConnect.model.Project;
import com.devconnect.DevConnect.service.ProjectService;

@Service
public class ProjectServiceImpl implements ProjectService {

    // In-Memory Storage
    // ConcurrentHashMap - Thread-safe HashMap
    private final Map<Long, Project> projectStore = new ConcurrentHashMap<>();

    // Automatically generates unique IDs
    private final AtomicLong idCounter = new AtomicLong(1);

    @Override
    public List<Project> getAllProjects() {
        return new ArrayList<>(projectStore.values());
    }

    @Override
    public Project getProjectById(Long id) {

        if (!projectStore.containsKey(id)) {
            return new Project();
        }

        return projectStore.get(id);
    }

    @Override
    public List<Project> getProjectBySkill(String skill){
        List<Project> projectWithSkill = new ArrayList<>();
        for(Project project : projectStore.values()){
            if(project.getSkills().contains(skill)){
                projectWithSkill.add((project));
            }
        }
        return projectWithSkill;
    }

    public List<Project> getProjectByDeveloperId(Long developerId){
        List<Project> projectsByDeveloper = new ArrayList<>();
        for(Project project : projectStore.values()){
            if (project.getMembersId() != null && project.getMembersId().contains(developerId)) {
                projectsByDeveloper.add(project);
            }
        }
        return projectsByDeveloper;
    }

    @Override
    public Project createProject(Project project) {
        // Assign ID
        project.setProjectId(idCounter.getAndIncrement());
        // Store the project
        projectStore.put(project.getProjectId(), project);
        return project;
    }

    public List<Project> replaceProject(Long projectId, Project project){
        // Check whether project exists
        if (!projectStore.containsKey(projectId)) {
            return null;
        }
        // Preserve the existing project ID
        project.setProjectId(projectId);
        // Replace the existing project
        projectStore.put(projectId, project);
        // Return all projects
        return new ArrayList<>(projectStore.values());
    }

    public List<Project> updateProject(Long projectId, Map<String , Object> updatedValues){
        // Find the existing project
        Project existingProject = projectStore.get(projectId);
        if (existingProject == null) {
            return null;
        }
        // Update only the fields provided
        updatedValues.forEach((key, value) -> {
            switch (key) {
                case "projectTitle":
                    existingProject.setProjectTitle((String) value);
                    break;
                case "projectDescription":
                    existingProject.setProjectDescription((String) value);
                    break;
                case "skills":
                    existingProject.setSkills((List<String>) value);
                    break;
                case "projectOwnerId":
                    existingProject.setProjectOwnerId(((Number) value).longValue());
                    break;
                case "gitHubUrl":
                    existingProject.setGitHubUrl((String) value);
                    break;
                case "membersId":
                    existingProject.setMembersId(
                        ((List<?>) value).stream()
                            .map(v -> ((Number) v).longValue())
                            .toList()
                    );
                    break;
                default:
                    throw new IllegalArgumentException("Invalid field: " + key);
            }
        });
        // Save updated project
        projectStore.put(projectId, existingProject);
        // Return all projects
        return new ArrayList<>(projectStore.values());
    }
}
