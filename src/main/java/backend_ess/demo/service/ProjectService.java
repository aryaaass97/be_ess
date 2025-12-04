package backend_ess.demo.service;

import backend_ess.demo.entity.Project;
import backend_ess.demo.repository.ProjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjectService {

    private final ProjectRepository repo;

    public Project create(Project p) {
        return repo.save(p);
    }

    public List<Project> all() {
        return repo.findAll();
    }
}
