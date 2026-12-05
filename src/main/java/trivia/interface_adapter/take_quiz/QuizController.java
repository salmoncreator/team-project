package trivia.interface_adapter.take_quiz;

import trivia.use_case.take_quiz.QuizInputBoundary;

/** Translates UI commands into calls on the take-quiz input boundary. */
public final class QuizController {
  private final QuizInputBoundary interactor;

  /**
   * Creates a controller for the given use case.
   *
   * @param interactor take-quiz input boundary
   */
  public QuizController(QuizInputBoundary interactor) {
    this.interactor = interactor;
  }

  /**
   * Forwards a request to start the selected quiz.
   *
   * @param name participant name from the view
   * @param quizId identifier selected in the view
   */
  public void startQuiz(String name, String quizId) {
    interactor.startQuiz(name, quizId);
  }

  /**
   * Forwards a submitted choice to the use case.
   *
   * @param answerIndex zero-based selected choice, or null if none was selected
   */
  public void submitAnswer(Integer answerIndex) {
    interactor.submitAnswer(answerIndex);
  }
}
