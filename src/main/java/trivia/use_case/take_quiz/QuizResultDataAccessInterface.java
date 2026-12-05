package trivia.use_case.take_quiz;

import java.io.IOException;
import trivia.entity.QuizResult;

/** Persistence port for completed quiz attempts. */
public interface QuizResultDataAccessInterface {
  /**
   * Records one completed quiz result.
   *
   * @param result the completed result to save
   * @throws IOException if the result cannot be written
   */
  void save(QuizResult result) throws IOException;
}
