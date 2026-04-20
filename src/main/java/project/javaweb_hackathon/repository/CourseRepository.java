package project.javaweb_hackathon.repository;

import org.springframework.stereotype.Repository;
import project.javaweb_hackathon.service.CourseService;
import java.util.ArrayList;
import java.util.List;

@Repository
public class CourseRepository {
    private final List<CourseService.Course> courses = new ArrayList<>();
    public CourseRepository() {
        courses.add(new CourseService.Course("1", "Java Programming", "John Doe", 40, "java_thumbnail.jpg"));
        courses.add(new CourseService.Course("2", "Web Development", "Jane Smith", 30, "webdev_thumbnail.jpg"));
        courses.add(new CourseService.Course("3", "Data Science", "Alice Johnson", 50, "datascience_thumbnail.jpg"));
    }

    public List<CourseService.Course> getCourses() {
        return new ArrayList<>(courses);
    }

    public void addCourse(CourseService.Course course) {
        courses.add(course);
    }

    public void updateCourse(CourseService.Course course) {
        courses.stream()
                .filter(c -> c.getId().equals(course.getId()))
                .findFirst()
                .ifPresent(c -> {
                    c.setCourseName(course.getCourseName());
                    c.setInstructor(course.getInstructor());
                    c.setDuration(course.getDuration());
                    c.setThumbnail(course.getThumbnail());
                });
    }
    public void deleteCourse(String id) {
        courses.removeIf(c -> c.getId().equals(id));
    }
}
