package backend_ess.demo.controller;

import backend_ess.demo.entity.Attendance;
import backend_ess.demo.service.AttendanceService;
import backend_ess.demo.payload.CheckInRequest;
import backend_ess.demo.payload.CheckOutRequest;
import backend_ess.demo.payload.StatusRequest;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import java.util.List;

@RestController
@RequestMapping("/api/attendance")
@RequiredArgsConstructor
public class AttendanceController {

    private final AttendanceService attendanceService;

    @PostMapping("/check-in")
    public Attendance checkIn(@RequestBody CheckInRequest request) {
        return attendanceService.checkIn(request);
    }

    @PostMapping("/check-out")
    public Attendance checkOut(@RequestBody CheckOutRequest request) {
        return attendanceService.checkOut(request);
    }

    @PostMapping("/request-status")
    public Attendance requestStatus(@RequestBody StatusRequest request) {
        return attendanceService.requestStatus(request);
    }

    @GetMapping("/history/{employeeId}")
    public List<Attendance> history(@PathVariable Long employeeId) {
        return attendanceService.getHistory(employeeId);
    }

    @GetMapping("/summary/{employeeId}")
    public Double summary(
            @PathVariable Long employeeId,
            @RequestParam int month,
            @RequestParam int year
    ) {
        return attendanceService.getMonthlySummary(employeeId, month, year);
    }
}
