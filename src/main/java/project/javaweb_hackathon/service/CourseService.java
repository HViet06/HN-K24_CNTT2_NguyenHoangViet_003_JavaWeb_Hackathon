package project.javaweb_hackathon.service;

import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;
import project.javaweb_hackathon.repository.CourseRepository;
import java.util.List;
import java.util.UUID;

@Service
public class CourseService {
    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public List<Course> getCourses() {
        return courseRepository.getCourses();
    }

    public Course getCourseById(String id) {
        return courseRepository.getCourses().stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public void enrollCourse(String courseId) {
        // TODO: implement enrollment logic
    }

    public void addCourse(Course course) {
        if (course.getId() == null || course.getId().isEmpty()) {
            course.setId(UUID.randomUUID().toString());
        }
        courseRepository.addCourse(course);
    }

    public void updateCourse(Course course) {
        courseRepository.updateCourse(course);
    }

    public void deleteCourse(String id) {
        courseRepository.deleteCourse(id);
    }

    public static class Course {
        private String id;
        private String courseName;
        private String instructor;
        private int duration;
        private String thumbnail;

        public Course() {}

        public Course(String id, String courseName, String instructor, int duration, String thumbnail) {
            this.id = id;
            this.courseName = courseName;
            this.instructor = instructor;
            this.duration = duration;
            this.thumbnail = thumbnail;
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getCourseName() {
            return courseName;
        }

        public void setCourseName(String courseName) {
            this.courseName = courseName;
        }

        public String getInstructor() {
            return instructor;
        }

        public void setInstructor(String instructor) {
            this.instructor = instructor;
        }

        public int getDuration() {
            return duration;
        }

        public void setDuration(int duration) {
            this.duration = duration;
        }

        public String getThumbnail() {
            return thumbnail;
        }
        public void setThumbnail(String thumbnail) {
            this.thumbnail = thumbnail;
        }
    }
}
