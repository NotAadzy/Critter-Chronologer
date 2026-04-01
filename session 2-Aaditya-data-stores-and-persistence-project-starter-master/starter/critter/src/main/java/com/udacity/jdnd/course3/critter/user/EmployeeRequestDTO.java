package com.udacity.jdnd.course3.critter.user;
import java.time.LocalDate;
import java.util.Set;
/**
 * Represents the form that employee request data takes. Does not map
 * to the database directly.
 */
import com.udacity.jdnd.course3.critter.entity.EmployeeSkill;
public class EmployeeRequestDTO {
    private Set<EmployeeSkill> skills;
    private LocalDate date;

    public Set<EmployeeSkill> getSkills() {
        return skills;
    }
    public void setSkills(Set<EmployeeSkill> skills) {
        this.skills = skills;
    }
    public LocalDate getDate() {
        return date;
    }
    public void setDate(LocalDate date) {
        this.date = date;
    }
}
