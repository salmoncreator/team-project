package trivia.use_case.take_quiz;

/** Output boundary for reporting quiz state and validation errors to an adapter. */
public interface QuizOutputBoundary {
  /**
   * Publishes an updated quiz state.
   *
   * @param output current state to present
   */
  void present(QuizOutputData output);

  /**
   * Publishes an error without advancing the active attempt.
   *
   * @param message user-readable error information
   */
  void presentError(String message);
}
