package project.javaweb_hackathon.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import project.javaweb_hackathon.service.CourseService;

@Controller
@RequestMapping("/courses")
public class CourseController {
    private final CourseService courseService;
    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }
    @GetMapping
    public String showCourse(Model model) {
        model.addAttribute("courses", courseService.getCourses());
        return "table-course";
    }

    @GetMapping("/{id}")
    public String showCourseDetail(@PathVariable String id, Model model) {
        CourseService.Course course = courseService.getCourseById(id);
        if (course == null) {
            return "redirect:/courses";
        }
        model.addAttribute("course", course);
        return "course_detail";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("course", new CourseService.Course());
        return "add-course";
    }

    @PostMapping("/add")
    public String addCourse(@ModelAttribute CourseService.Course course, Model model) {

        if (!isValidCourse(course, model)) {
            return "add-course";
        }
        courseService.addCourse(course);
        return "redirect:/courses";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable String id, Model model) {
        CourseService.Course course = courseService.getCourseById(id);
        if (course == null) {
            return "redirect:/courses";
        }
        model.addAttribute("course", course);
        model.addAttribute("editMode", true);
        return "add-course";
    }

    @PostMapping("/edit/{id}")
    public String editCourse(@PathVariable String id, @ModelAttribute CourseService.Course course, Model model) {
        if (!isValidCourse(course, model)) {
            model.addAttribute("editMode", true);
            return "add-course";
        }
        course.setId(id);
        courseService.updateCourse(course);
        return "redirect:/courses";
    }

    @GetMapping("/delete/{id}")
    public String deleteCourse(@PathVariable String id) {
        courseService.deleteCourse(id);
        return "redirect:/courses";
    }

    @PostMapping("/enroll")
    public String enrollCourse(@RequestParam String courseId) {
        courseService.enrollCourse(courseId);
        return "redirect:/courses";
    }

    private boolean isValidCourse(CourseService.Course course, Model model) {
        boolean valid = true;

        if (course.getCourseName() == null || course.getCourseName().trim().isEmpty()) {
            model.addAttribute("nameError", "Tên khóa học không được để trống");
            valid = false;
        } else if (course.getCourseName().length() < 5 || course.getCourseName().length() > 100) {
            model.addAttribute("nameError", "Tên khóa học phải từ 5 đến 100 ký tự");
            valid = false;
        }
        if (course.getInstructor() == null || course.getInstructor().trim().isEmpty()) {
            model.addAttribute("instructorError", "Giảng viên không được để trống");
            valid = false;
        }
        if (course.getDuration() <= 0 || course.getDuration() >= 500) {
            model.addAttribute("durationError", "Thời lượng khóa học phải từ 1 đến 500 giờ");
            valid = false;
        }
        return valid;
    }
}
