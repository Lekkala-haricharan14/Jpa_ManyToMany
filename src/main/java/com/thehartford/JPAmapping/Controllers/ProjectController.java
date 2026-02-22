package com.thehartford.JPAmapping.Controllers;

import com.thehartford.JPAmapping.Models.Project;
import com.thehartford.JPAmapping.Services.ProjectService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {
    private final ProjectService projectService;
    ProjectController(ProjectService projectService){
        this.projectService=projectService;
    }
    @PostMapping("/add")
    public ResponseEntity<Project> addProject(@RequestBody Project project) {
        Project proj = projectService.addProject(project);
        return ResponseEntity.ok(proj);
    }
    @GetMapping
    public ResponseEntity<List<Project>> getAllProjects() {
        List<Project> projects = projectService.getAllProjects();
        return ResponseEntity.ok(projects);
    }
}
