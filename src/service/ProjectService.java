package service;

import model.Project;
import repository.ProjectRepository;
import repository.TaskRepository;

import java.util.List;
import java.util.UUID;

public class ProjectService {
    private final ProjectRepository projectRepository;
    private final TaskRepository taskRepository;

    public ProjectService(ProjectRepository projectRepository, TaskRepository taskRepository) {
        this.projectRepository = projectRepository;
        this.taskRepository = taskRepository;
    }

    public Project createProject(String name, String description) {
        String id = "PRJ-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        Project project = new Project(id, name, description);
        projectRepository.save(project);
        System.out.println("Project created: " + project);
        return project;
    }

    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    public Project getProjectById(String id) {
        return projectRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Project not found: " + id));
    }

    public void deleteProject(String id) {
        Project project = getProjectById(id);
        // Also delete all tasks belonging to the project
        project.getTaskIds().forEach(taskRepository::deleteById);
        projectRepository.deleteById(id);
        System.out.println("Project [" + id + "] and its tasks have been deleted.");
    }
}
