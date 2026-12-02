
package com.devconnect.DevConnect.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.devconnect.DevConnect.model.Project;
import com.devconnect.DevConnect.service.ProjectService;


@RestController
@RequestMapping("/api/v1/projects")
public class ProjectController {

    private final ProjectService projectService;

    // Constructor Injection
    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    // Get all projects
    @GetMapping
    public ResponseEntity<List<Project>> getAllProjects() {
        List<Project> projects = projectService.getAllProjects();
        if(projects == null || projects.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(projects);
    }

    // Get project by ID
    @GetMapping("/{projectId}")
    public ResponseEntity<Project> getProjectById(@PathVariable Long projectId) {
        Project project = projectService.getProjectById(projectId);
        if(project == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @GetMapping("/search")
    public ResponseEntity<List<Project>> getProjectBySkill(@RequestParam String skill){
        List<Project> projects = projectService.getProjectBySkill(skill);
        if(projects == null || projects.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(projects);
    }

    @GetMapping("/developer/{developerId}")
    public ResponseEntity<List<Project>> getProjectByDeveloperId(@PathVariable Long developerId){
        List<Project> developerProjects = projectService.getProjectByDeveloperId(developerId);
        if(developerProjects == null || developerProjects.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(developerProjects);
    }

    // Create a new project
    @PostMapping
    public ResponseEntity<Project> createProject(@RequestBody Project project) {
        Project newProject = projectService.createProject(project);
        if(newProject == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(newProject);
    }

    @PutMapping("/{projectId}")
    public ResponseEntity<List<Project>> replaceProject(@PathVariable Long projectId,
                                                        @RequestBody Project project) {
        List<Project> updatedProject = projectService.replaceProject(projectId , project);
        if (updatedProject == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(updatedProject);                                      
    }

    @PatchMapping("/{projectId}")
    public ResponseEntity<List<Project>> updateProject(@PathVariable Long projectId,
                                                        @RequestBody Map<String , Object> updatedValues) {
        List<Project> updatedProject = projectService.updateProject(projectId, updatedValues);
        if (updatedProject == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(updatedProject);                                                   
    }

}
