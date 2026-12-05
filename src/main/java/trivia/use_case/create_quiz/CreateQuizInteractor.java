package trivia.use_case.create_quiz;

import java.io.IOException;
import java.util.List;
import java.util.UUID;
import trivia.entity.Question;
import trivia.entity.Quiz;

/**
 * Creates or edits a quiz and persists it through an abstraction.
 *
 * <p>Validation and storage failures are reported through the output boundary.
 */
public final class CreateQuizInteractor {
  /** Persistence port used by the quiz-creation use case. */
  public interface Repository {
    /**
     * Saves a created or edited quiz.
     *
     * @param quiz validated quiz to save
     * @throws IOException if persistence fails
     */
    void save(Quiz quiz) throws IOException;
  }

  /** Output port for save success and failure notifications. */
  public interface Output {
    /**
     * Notifies the caller that the quiz was saved.
     *
     * @param quiz the saved quiz
     */
    void saved(Quiz quiz);

    /**
     * Notifies the caller that a save was rejected or failed.
     *
     * @param message reason the quiz could not be saved
     */
    void failed(String message);
  }

  private final Repository repository;
  private final Output output;

  /**
   * Configures the quiz-creation use case.
   *
   * @param repository data access port for saving quizzes
   * @param output notification boundary for the result of a save
   */
  public CreateQuizInteractor(Repository repository, Output output) {
    this.repository = repository;
    this.output = output;
  }

  /**
   * Validates, creates, and saves a quiz, retaining its ID when editing.
   *
   * @param existingId existing quiz ID, or null for a new quiz
   * @param title quiz title
   * @param questions questions to include in the saved quiz
   * @return true when validation and persistence both succeed
   */
  public boolean save(String existingId, String title, List<Question> questions) {
    String id = existingId == null ? UUID.randomUUID().toString() : existingId;
    Quiz quiz;
    try {
      quiz = new Quiz(id, title == null ? "" : title.strip(), questions);
      repository.save(quiz);
    } catch (IllegalArgumentException ex) {
      output.failed(ex.getMessage());
      return false;
    } catch (IOException ex) {
      output.failed("Could not save quiz: " + ex.getMessage());
      return false;
    }
    output.saved(quiz);
    return true;
  }
}
