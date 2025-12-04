package backend_ess.demo.payload;

import lombok.Data;

@Data
public class CheckInRequest {
    private Long employeeId;
    private Long projectId;
    private String activityText;
}
