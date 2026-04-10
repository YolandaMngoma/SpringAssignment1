package com.yolandamngoma.springassignment1;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.ArrayList;
import java.util.List;
@RestController

public class CourseController {
    private List<Course> courses = new ArrayList<>();

    @PostMapping("/courses")
    public Course addCourse(@Valid @RequestBody Course course) {
        courses.add(course);
        return course;
    }
    @GetMapping("/courses")
    public List<Course> getCourses() {
        return courses;
    }
    @PutMapping("/courses/{index}")
    public Course updateCourse(@PathVariable int index, @RequestBody Course course) {
        courses.set(index, course);
        return course;
    }
    @DeleteMapping("/courses/{index}")
    public String deleteCourse(@PathVariable int index) {
        courses.remove(index);
        return "Course deleted";
    }

    @GetMapping("/courses/html")
    public String getCoursesHtml() {
        return "<html><body>" +

                "<h2>Foundation Courses</h2>" +
                "<table border='1'>" +
                "<tr><th>Course Name</th><th>Module Code</th><th>NQF Level</th><th>Duration</th></tr>" +
                "<tr><td>Introduction to Programming</td><td>CSC101</td><td>5</td><td>1 Semester</td></tr>" +
                "<tr><td>Computer Literacy</td><td>CSC102</td><td>5</td><td>1 Semester</td></tr>" +
                "</table>" +

                "<h2>Undergraduate Courses</h2>" +
                "<table border='1'>" +
                "<tr><th>Course Name</th><th>Module Code</th><th>NQF Level</th><th>Duration</th></tr>" +
                "<tr><td>Data Structures</td><td>CSC201</td><td>6</td><td>3 Years</td></tr>" +
                "<tr><td>Operating Systems</td><td>CSC202</td><td>6</td><td>3 Years</td></tr>" +
                "<tr><td>Database Systems</td><td>CSC203</td><td>6</td><td>3 Years</td></tr>" +
                "<tr><td>Software Engineering</td><td>CSC204</td><td>6</td><td>3 Years</td></tr>" +
                "<tr><td>Computer Networks</td><td>CSC205</td><td>6</td><td>3 Years</td></tr>" +
                "</table>" +

                "<h2>Honours Courses</h2>" +
                "<table border='1'>" +
                "<tr><th>Course Name</th><th>Module Code</th><th>NQF Level</th><th>Duration</th></tr>" +
                "<tr><td>Advanced Algorithms</td><td>CSC701</td><td>8</td><td>1 Year</td></tr>" +
                "<tr><td>Machine Learning</td><td>CSC702</td><td>8</td><td>1 Year</td></tr>" +
                "<tr><td>Distributed Systems</td><td>CSC703</td><td>8</td><td>1 Year</td></tr>" +
                "<tr><td>Cybersecurity</td><td>CSC704</td><td>8</td><td>1 Year</td></tr>" +
                "</table>" +

                "</body></html>";
    }
}
