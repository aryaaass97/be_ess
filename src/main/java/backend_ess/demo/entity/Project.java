package backend_ess.demo.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "projects",
       uniqueConstraints = {@UniqueConstraint(columnNames = "project_code")})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "project_code", nullable = false, length = 50)
    private String projectCode;

    @Column(name = "project_name", nullable = false, length = 200)
    private String projectName;

    @Column(name = "client_name", length = 200)
    private String clientName;
}
