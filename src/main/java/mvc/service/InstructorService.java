package mvc.service;

import mvc.entity.Course;
import mvc.entity.Instructor;
import mvc.repo.InstructorRepo;

import java.util.List;

public interface InstructorService {
    void saveInstructor(Instructor instructor);
    List<Instructor> getAllInstructors();
    Instructor getInstructorById(Long id);
    void updateInstructor(Long id, Instructor instructor);
    void deleteInstructor(Long id);
    List<Course> getCourses(Long instructorId);
}
