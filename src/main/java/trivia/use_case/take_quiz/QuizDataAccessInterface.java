package trivia.use_case.take_quiz;

import java.util.List;
import java.util.Optional;
import trivia.entity.Quiz;

/** Data-access port used to list and look up quizzes without coupling the use case to storage. */
public interface QuizDataAccessInterface {
  /**
   * Lists the quizzes a participant can select.
   *
   * @return the available quizzes
   */
  List<Quiz> getAvailableQuizzes();

  /**
   * Looks up a quiz by its stable identifier.
   *
   * @param quizId the quiz ID to locate
   * @return the matching quiz, or empty if none exists
   */
  Optional<Quiz> findById(String quizId);
}
