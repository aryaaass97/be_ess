package backend_ess.demo.controller;

import backend_ess.demo.entity.Employee;
import backend_ess.demo.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService service;

    @PostMapping
    public Employee create(@RequestBody Employee e) { return service.create(e); }

    @GetMapping
    public List<Employee> all() { return service.all(); }

    @GetMapping("/{id}")
    public Employee get(@PathVariable Long id) { return service.get(id); }
}
