package backend_ess.demo.payload;

import backend_ess.demo.entity.AttendanceStatus;
import lombok.Data;

import java.time.LocalDate;

@Data
public class StatusRequest {
    private Long employeeId;
    private LocalDate date;
    private AttendanceStatus status;
}
