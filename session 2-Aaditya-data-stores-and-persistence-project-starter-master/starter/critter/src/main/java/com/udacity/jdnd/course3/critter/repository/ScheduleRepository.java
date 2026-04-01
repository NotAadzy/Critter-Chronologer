package com.udacity.jdnd.course3.critter.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.udacity.jdnd.course3.critter.entity.schedule.Schedule;

public interface ScheduleRepository extends JpaRepository<Schedule, Long> {
}