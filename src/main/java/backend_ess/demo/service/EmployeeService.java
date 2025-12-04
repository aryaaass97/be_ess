package backend_ess.demo.service;

import backend_ess.demo.entity.Employee;
import backend_ess.demo.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository repo;

    public Employee create(Employee e) {
        e.setCreatedAt(OffsetDateTime.now());
        return repo.save(e);
    }

    public List<Employee> all() {
        return repo.findAll();
    }

    public Employee get(Long id) {
        return repo.findById(id).orElseThrow();
    }
}
