package mvc.service.Impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import mvc.entity.Course;
import mvc.entity.Instructor;
import mvc.repo.CourseRepo;
import mvc.repo.InstructorRepo;
import mvc.service.CourseService;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {
    private final CourseRepo  courseRepo;
    private final InstructorRepo instructorRepo;
    @Override
    public void saveCourse(Course course) {
        courseRepo.saveCourse(course);
    }

    @Override
    @Transactional
    public void assignInstructor(Long courseId, Long instructorId) {
        Course course = courseRepo.getCourseById(courseId);
        Instructor instructor = instructorRepo.getInstructorById(instructorId);
        course.getInstructors().add(instructor);
        instructor.getCourses().add(course);
        courseRepo.merge(course);
    }


    @Override
    public List<Course> getAllCourses() {
        return courseRepo.getAllCourses();
    }

    @Override
    public Course getCourseById(Long id) {
        return courseRepo.getCourseById(id);
    }

    @Override
    public void updateCourse(Long id, Course course, MultipartFile imageFile) throws IOException {
    courseRepo.updateCourse(id, course, imageFile );
    }

    @Override
    public void deleteCourse(Long id) {
    courseRepo.deleteCourse(id);
    }
}
