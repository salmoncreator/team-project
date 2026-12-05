package trivia.interface_adapter.create_quiz;

import java.util.List;
import trivia.entity.Question;
import trivia.use_case.create_quiz.CreateQuizInteractor;

/** Adapts quiz-editor commands to the creation use case. */
public final class CreateQuizController {
  private final CreateQuizInteractor interactor;

  /**
   * Creates a controller for quiz creation and editing.
   *
   * @param interactor quiz-creation use case
   */
  public CreateQuizController(CreateQuizInteractor interactor) {
    this.interactor = interactor;
  }

  /**
   * Requests validation and storage of a new or edited quiz.
   *
   * @param existingId existing quiz ID, or null when creating a quiz
   * @param title quiz title
   * @param questions questions drafted by the creator
   * @return true when the quiz was saved
   */
  public boolean save(String existingId, String title, List<Question> questions) {
    return interactor.save(existingId, title, questions);
  }
}
