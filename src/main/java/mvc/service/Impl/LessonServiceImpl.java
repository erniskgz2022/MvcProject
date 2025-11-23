package mvc.service.Impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import mvc.entity.Lesson;
import mvc.repo.LessonRepo;
import mvc.service.LessonService;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@Transactional
@RequiredArgsConstructor
public class LessonServiceImpl implements LessonService {
    private final LessonRepo lessonRepo;
    @Override
    public void addLesson(Lesson lesson, Long courseId) {
        lessonRepo.addLesson(lesson);
    }

    @Override
    public void addLessonToCourse(Long courseId, Lesson lesson) {
        lessonRepo.addLessonToCourse(courseId, lesson);
    }

    @Override
    public List<Lesson> getAllLessons() {
        return lessonRepo.getAllLessons();
    }

    @Override
    public Lesson getLessonById(Long id) {
        return lessonRepo.getLessonById(id);
    }

    @Override
    public void updateLesson(Long id, Lesson lesson) {
    lessonRepo.updateLesson(id, lesson);
    }

    @Override
    public void deleteLesson(Long id) {
    lessonRepo.deleteLesson(id);
    }
}
