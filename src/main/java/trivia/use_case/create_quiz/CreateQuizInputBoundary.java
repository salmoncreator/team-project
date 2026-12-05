package trivia.use_case.create_quiz;

import trivia.entity.Question;

import java.util.List;

public interface CreateQuizInputBoundary {
    boolean save(String existingId, String title, List<Question> questions);
}
