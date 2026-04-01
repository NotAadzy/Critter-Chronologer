import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List; 
@RestController
@RequestMapping("/schedule")
public class ScheduleController {

    @Autowired
    private ScheduleService scheduleService;

    @GetMapping
    public List<Schedule> getAllSchedules() {
        return scheduleService.getAllSchedules();
    }
    @GetMapping("/pet/{petId}")
    public List<Schedule> getScheduleForPet(@PathVariable Long petId) {
        return scheduleService.getScheduleForPet(petId);
    }
    @GetMapping("/employee/{employeeId}")
    public List<Schedule> getScheduleForEmployee(@PathVariable Long employeeId) {
        return scheduleService.getScheduleForEmployee(employeeId); 
    }
    @PostMapping
    public Schedule createSchedule(@RequestBody Schedule schedule, @RequestParam List<Long> employeeIds, @RequestParam List<Long> petIds) {
        return scheduleService.createSchedule(schedule, employeeIds, petIds);
    }
}
