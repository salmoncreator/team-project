package trivia.interface_adapter.take_quiz;

import trivia.use_case.take_quiz.QuizOutputBoundary;
import trivia.use_case.take_quiz.QuizOutputData;

/** Converts take-quiz use-case notifications into observable view-model changes. */
public final class QuizPresenter implements QuizOutputBoundary {
  private final QuizViewModel viewModel;

  /**
   * Creates a presenter for the quiz view model.
   *
   * @param viewModel state holder observed by the view
   */
  public QuizPresenter(QuizViewModel viewModel) {
    this.viewModel = viewModel;
  }

  /**
   * Publishes updated quiz content and progress.
   *
   * @param output current use-case output
   */
  @Override
  public void present(QuizOutputData output) {
    viewModel.setState(output);
  }

  /**
   * Notifies the view model of a validation or action failure.
   *
   * @param message error text to display
   */
  @Override
  public void presentError(String message) {
    viewModel.showError(message);
  }
}
