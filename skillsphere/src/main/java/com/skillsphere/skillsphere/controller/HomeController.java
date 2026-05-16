package com.skillsphere.skillsphere.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.skillsphere.skillsphere.model.Course;
import com.skillsphere.skillsphere.model.User;
import com.skillsphere.skillsphere.repository.UserRepository;

import jakarta.servlet.http.HttpSession;

@Controller
public class HomeController {
    @GetMapping("/hello")
@ResponseBody
public String hello(){

    return "HELLO TEST";
}

    private final UserRepository userRepository;

    public HomeController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    private final List<Course> enrolledCourses = new ArrayList<>();
    private final List<Integer> completedCourses = new ArrayList<>();


    // HOME PAGE

    @GetMapping("/")
    public String home(Model model) {

        model.addAttribute(
                "courses",
                getCourses()
        );

        return "index";
    }


    // REGISTER

    @GetMapping("/register")
    public String registerPage() {

        return "register";
    }

    @PostMapping("/register")
    public String registerUser(
            @RequestParam String name,
            @RequestParam String email,
            @RequestParam String password,
            Model model) {

        User existingUser =
                userRepository.findByEmail(email);

        if(existingUser != null){

            model.addAttribute(
                    "message",
                    "Email already registered!"
            );

            return "register";
        }

        User user =
                new User(name,email,password);

        userRepository.save(user);

        model.addAttribute(
                "success",
                "Successfully Registered!"
        );

        return "login";
    }


    // LOGIN

    @GetMapping("/login")
    public String loginPage() {

        return "login";
    }

   @PostMapping("/login")
public String loginUser(
        @RequestParam String email,
        @RequestParam String password,
        Model model,
        HttpSession session){

    User user =
            userRepository.findByEmail(email);

    if(user != null &&
       user.getPassword().equals(password)){

        session.setAttribute(
                "loggedInUser",
                user
        );

        model.addAttribute(
                "courses",
                getCourses()
        );

        return "index";
    }

    model.addAttribute(
            "message",
            "Invalid Email or Password!"
    );

    return "login";
}

    // ENROLL COURSE

    @GetMapping("/enroll/{id}")
public String enroll(
        @PathVariable int id,
        HttpSession session,
        Model model){

    User user = (User) session.getAttribute("loggedInUser");

    if(user == null){
        return "redirect:/login";
    }

    for(Course course : getCourses()){

        if(course.getId() == id){

            boolean alreadyEnrolled = enrolledCourses.stream()
                    .anyMatch(c -> c.getId() == id);

            if(!alreadyEnrolled){
                enrolledCourses.add(course);
            }

            model.addAttribute("successMessage",
                    "Successfully enrolled in " + course.getTitle());

            break;
        }
    }

    model.addAttribute("courses", getCourses());

    return "index";
}

    // DASHBOARD

    @GetMapping("/mycourses")
    public String myCourses(
            Model model){

        model.addAttribute(
                "enrolledCourses",
                enrolledCourses
        );
        model.addAttribute(
        "completedCourses",
        completedCourses
);

        return "mycourses";
    }

@GetMapping("/complete/{id}")
public String completeCourse(
        @PathVariable int id){

    return "redirect:/certificate/" + id;
}
    // COURSE PAGE

    @GetMapping("/course/{id}")
    public String courseDetails(
            @PathVariable int id,
            Model model){

        for(Course course:getCourses()){

            if(course.getId()==id){

                model.addAttribute(
                        "course",
                        course
                );

                return "course-details";
            }
        }

        return "redirect:/";
    }





    // CERTIFICATE

   @GetMapping("/certificate/{id}")
public String certificate(
        @PathVariable int id,
        Model model,
        HttpSession session){

    User user = (User) session.getAttribute("loggedInUser");

    if(user == null){
        return "redirect:/login";
    }

    String courseName = "";

    for(Course course : getCourses()){

        if(course.getId() == id){
            courseName = course.getTitle();
            break;
        }
    }

    model.addAttribute("studentName", user.getName());
    model.addAttribute("courseName", courseName);

    return "certificate";
}
    // COURSE LIST

    private List<Course> getCourses(){

        List<Course> courses =
                new ArrayList<>();


        courses.add(new Course(
                1,
                "Java Full Stack",
                "Complete frontend and backend Java development.",
                "3 Months",
                "/images/java.PNG",
                "https://www.youtube.com/embed/GoXwIVyNvX0"
        ));


        courses.add(new Course(
                2,
                "Spring Boot Masterclass",
                "Learn Spring Boot and build real applications.",
                "2 Months",
                "/images/spring.jpg",
                "https://www.youtube.com/embed/9SGDpanrc8U"
        ));


        courses.add(new Course(
                3,
                "Frontend Development",
                "Master HTML CSS and JavaScript.",
                "2.5 Months",
                "/images/front.jpg",
                "https://www.youtube.com/embed/zJSY8tbf_ys"
        ));


        courses.add(new Course(
                4,
                "MySQL Database",
                "Learn database design and SQL.",
                "1 Month",
                "/images/sql.png",
                "https://www.youtube.com/embed/7S_tz1z_5bA"
        ));

        return courses;
    }

}