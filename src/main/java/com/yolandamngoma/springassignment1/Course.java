package com.yolandamngoma.springassignment1;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
public class Course {
    @NotBlank(message = "Course name is required")
    private String courseName;

    @NotBlank(message = "Module code is required")
    private String moduleCode;

    @NotNull(message = "NQF level is required")
    private Integer nqfLevel;

    @NotBlank(message = "Duration is required")
    private String duration;

    public Course() {}

    public Course(String courseName, String moduleCode, Integer nqfLevel, String duration) {
        this.courseName = courseName;
        this.moduleCode = moduleCode;
        this.nqfLevel = nqfLevel;
        this.duration = duration;
    }

    // Getters and Setters
    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }

    public String getModuleCode() { return moduleCode; }
    public void setModuleCode(String moduleCode) { this.moduleCode = moduleCode; }

    public Integer getNqfLevel() { return nqfLevel; }
    public void setNqfLevel(Integer nqfLevel) { this.nqfLevel = nqfLevel; }

    public String getDuration() { return duration; }
    public void setDuration(String duration) { this.duration = duration; }
}


