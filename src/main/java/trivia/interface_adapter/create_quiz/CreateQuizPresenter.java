package trivia.interface_adapter.create_quiz;

import java.util.function.Consumer;
import trivia.entity.Quiz;
import trivia.use_case.create_quiz.CreateQuizInteractor;

/** Adapts save results to UI callbacks for quiz selection and notifications. */
public final class CreateQuizPresenter implements CreateQuizInteractor.Output {
  private final Consumer<Quiz> selectQuiz;
  private final Consumer<String> showMessage;

  /**
   * Creates a presenter from two UI callback functions.
   *
   * @param selectQuiz callback selecting a successfully saved quiz
   * @param showMessage callback showing a success or failure message
   */
  public CreateQuizPresenter(Consumer<Quiz> selectQuiz, Consumer<String> showMessage) {
    this.selectQuiz = selectQuiz;
    this.showMessage = showMessage;
  }

  /**
   * Selects the newly saved quiz and displays confirmation.
   *
   * @param quiz quiz that has been saved
   */
  @Override
  public void saved(Quiz quiz) {
    selectQuiz.accept(quiz);
    showMessage.accept("Quiz saved.");
  }

  /**
   * Displays why quiz creation or editing failed.
   *
   * @param message failure description
   */
  @Override
  public void failed(String message) {
    showMessage.accept(message);
  }
}
