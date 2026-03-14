package com.yolandamngoma.springassignment1;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class CourseController {
    @GetMapping("/courses")
    public String getCourses() {
        return "Foundation Courses:\n" +
                "1. Introduction to Programming\n" +
                "2. Computer Literacy\n\n" +

                "Undergraduate Courses:\n" +
                "1. Data Structures\n" +
                "2. Operating Systems\n" +
                "3. Database Systems\n" +
                "4. Software Engineering\n" +
                "5. Computer Networks\n\n" +
                "Honours Courses:\n" +
                "1. Advanced Algorithms\n" +
                "2. Machine Learning\n" +
                "3. Distributed Systems\n" +
                "4. Cybersecurity";
    }
}
