package repository;

import model.Project;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class ProjectRepository {
    private final Map<String, Project> store = new HashMap<>();

    public void save(Project project) {
        store.put(project.getId(), project);
    }

    public Optional<Project> findById(String id) {
        return Optional.ofNullable(store.get(id));
    }

    public List<Project> findAll() {
        return new ArrayList<>(store.values());
    }

    public boolean existsById(String id) {
        return store.containsKey(id);
    }

    public void deleteById(String id) {
        store.remove(id);
    }
}
