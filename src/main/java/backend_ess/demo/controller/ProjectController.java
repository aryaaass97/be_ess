package backend_ess.demo.controller;

import backend_ess.demo.entity.Project;
import backend_ess.demo.service.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
@RequiredArgsConstructor
public class ProjectController {

    private final ProjectService service;

    @PostMapping
    public Project create(@RequestBody Project p) { return service.create(p); }

    @GetMapping
    public List<Project> all() { return service.all(); }
}
