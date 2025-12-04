package backend_ess.demo.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.OffsetDateTime;

@Entity
@Table(name = "attendances",
       indexes = {@Index(name = "idx_att_employee_date", columnList = "employee_id, date")})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Attendance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "employee_id", foreignKey = @ForeignKey(name = "fk_att_employee"))
    private Employee employee;

    @Column(name = "date", nullable = false)
    private LocalDate date;

    @Column(name = "check_in_time")
    private LocalTime checkInTime;

    @Column(name = "check_out_time")
    private LocalTime checkOutTime;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 20, nullable = false)
    private AttendanceStatus status;

    @Column(name = "total_hours", precision = 5, scale = 2)
    private Double totalHours;

    @Column(name = "overtime_hours", precision = 5, scale = 2)
    private Double overtimeHours;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id", foreignKey = @ForeignKey(name = "fk_att_project"))
    private Project project;

    @Column(name = "activity_text", columnDefinition = "TEXT")
    private String activityText;

    @Column(name = "created_at", nullable = false)
    private OffsetDateTime createdAt;
}
