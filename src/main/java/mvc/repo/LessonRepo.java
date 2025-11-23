package mvc.repo;

import mvc.entity.Lesson;
import mvc.entity.Student;

import java.util.List;

public interface LessonRepo {
    void  addLesson(Lesson lesson);
    void addLessonToCourse(Long courseId, Lesson lesson);
    List<Lesson> getAllLessons();
    Lesson getLessonById(Long id);
    void updateLesson(Long id,Lesson lesson);
    void deleteLesson(Long id);
}
