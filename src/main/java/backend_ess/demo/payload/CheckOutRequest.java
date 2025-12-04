package backend_ess.demo.payload;

import lombok.Data;

@Data
public class CheckOutRequest {
    private Long attendanceId;
    private String activityText;
}
