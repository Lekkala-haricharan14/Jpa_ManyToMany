package com.thehartford.JPAmapping.Services;

import com.thehartford.JPAmapping.Models.Project;
import com.thehartford.JPAmapping.Repo.ProjectRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectService {
    private final ProjectRepo projectRepository;
    ProjectService(ProjectRepo projectRepository) {
        this.projectRepository = projectRepository;
    }

    public Project addProject(Project project) {
        return projectRepository.save(project);
    }

    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }
}
