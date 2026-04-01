package com.udacity.jdnd.course3.critter.service;
import com.udacity.jdnd.course3.critter.entity.Employee;
import com.udacity.jdnd.course3.critter.entity.pet.Pet;
import com.udacity.jdnd.course3.critter.entity.schedule.Schedule;
import com.udacity.jdnd.course3.critter.repository.EmployeeRepository;
import com.udacity.jdnd.course3.critter.repository.PetRepository;
import com.udacity.jdnd.course3.critter.repository.ScheduleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ScheduleService {

    @Autowired
    private ScheduleRepository scheduleRepository;

    @Autowired
    private PetRepository petRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    public Schedule createSchedule(Schedule schedule, List<Long> employeeIds, List<Long> petIds) {

        List<Employee> employees = employeeRepository.findAllById(employeeIds);
        List<Pet> pets = petRepository.findAllById(petIds);
        schedule.setEmployees(employees);
        schedule.setPets(pets);

        return scheduleRepository.save(schedule);
    }

    public List<Schedule> getScheduleForPet(Long petId) {
        return scheduleRepository.findAll().stream()
                .filter(s -> s.getPets().stream()
                        .anyMatch(p -> p.getId().equals(petId)))
                .collect(Collectors.toList());
    }

    public List<Schedule> getScheduleForEmployee(Long employeeId) {
        return scheduleRepository.findAll().stream()
                .filter(s -> s.getEmployees().stream()
                        .anyMatch(e -> e.getId().equals(employeeId)))
                .collect(Collectors.toList());
    }

    public List<Schedule> getScheduleForCustomer(Long customerId) {
        return scheduleRepository.findAll().stream()
                .filter(s -> s.getPets().stream()
                        .anyMatch(p -> p.getCustomer() != null && p.getCustomer().getId().equals(customerId)))
                .collect(Collectors.toList());
    }

    public List<Schedule> getAllSchedules() {
        return scheduleRepository.findAll();
    }
}