package backend_ess.demo.service;

import backend_ess.demo.entity.*;
import backend_ess.demo.repository.*;
import backend_ess.demo.payload.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.*;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AttendanceService {

    private final AttendanceRepository attendanceRepo;
    private final EmployeeRepository employeeRepo;
    private final ProjectRepository projectRepo;

    /**
     * CHECK-IN
     */
    public Attendance checkIn(CheckInRequest request) {

        Employee employee = employeeRepo.findById(request.getEmployeeId())
                .orElseThrow(() -> new RuntimeException("Employee tidak ditemukan"));

        Project project = null;
        if (request.getProjectId() != null) {
            project = projectRepo.findById(request.getProjectId())
                    .orElseThrow(() -> new RuntimeException("Project tidak ditemukan"));
        }

        LocalDate today = LocalDate.now();

        // Cek apakah sudah check-in sebelumnya
        Attendance existing = attendanceRepo.findByEmployeeIdAndDate(employee.getId(), today);
        if (existing != null && existing.getCheckInTime() != null) {
            throw new RuntimeException("Anda sudah check-in hari ini");
        }

        Attendance attendance = Attendance.builder()
                .employee(employee)
                .project(project)
                .date(today)
                .checkInTime(LocalTime.now())
                .status(AttendanceStatus.HADIR)
                .activityText(request.getActivityText())
                .createdAt(OffsetDateTime.now())
                .build();

        return attendanceRepo.save(attendance);
    }

    /**
     * CHECK-OUT
     */
    public Attendance checkOut(CheckOutRequest request) {

        Attendance attendance = attendanceRepo.findById(request.getAttendanceId())
                .orElseThrow(() -> new RuntimeException("Data attendance tidak ditemukan"));

        if (attendance.getCheckOutTime() != null) {
            throw new RuntimeException("Anda sudah check-out hari ini");
        }

        LocalTime checkout = LocalTime.now();
        attendance.setCheckOutTime(checkout);

        // hitung total jam
        double total = Duration.between(attendance.getCheckInTime(), checkout).toMinutes() / 60.0;
        attendance.setTotalHours(total);

        // hitung lembur
        attendance.setOvertimeHours(Math.max(0, total - 8));

        // update aktivitas (opsional)
        if (request.getActivityText() != null) {
            attendance.setActivityText(request.getActivityText());
        }

        return attendanceRepo.save(attendance);
    }

    /**
     * CUTI / IZIN / SAKIT
     */
    public Attendance requestStatus(StatusRequest request) {

        Employee employee = employeeRepo.findById(request.getEmployeeId())
                .orElseThrow(() -> new RuntimeException("Employee tidak ditemukan"));

        Attendance existing = attendanceRepo.findByEmployeeIdAndDate(employee.getId(), request.getDate());

        if (existing == null) {
            existing = Attendance.builder()
                    .employee(employee)
                    .date(request.getDate())
                    .createdAt(OffsetDateTime.now())
                    .build();
        }

        existing.setStatus(request.getStatus());
        return attendanceRepo.save(existing);
    }

    /**
     * HISTORY
     */
    public List<Attendance> getHistory(Long employeeId) {
        return attendanceRepo.findByEmployeeIdOrderByDateDesc(employeeId);
    }

    /**
     * SUMMARY JAM KERJA PER BULAN
     */
    public Double getMonthlySummary(Long employeeId, int month, int year) {

        LocalDate start = LocalDate.of(year, month, 1);
        LocalDate end = start.withDayOfMonth(start.lengthOfMonth());

        List<Attendance> list =
                attendanceRepo.findByEmployeeIdAndDateBetween(employeeId, start, end);

        return list.stream()
                .map(a -> a.getTotalHours() == null ? 0.0 : a.getTotalHours())
                .reduce(0.0, Double::sum);
    }
}
