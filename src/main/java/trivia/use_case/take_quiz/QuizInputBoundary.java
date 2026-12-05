package trivia.use_case.take_quiz;

/** Input boundary defining the actions for taking a trivia quiz. */
public interface QuizInputBoundary {
  /**
   * Requests a new attempt of the selected quiz.
   *
   * @param participantName name entered by the quiz taker
   * @param quizId selected quiz identifier
   */
  void startQuiz(String participantName, String quizId);

  /**
   * Submits the participant's selection for the current question.
   *
   * @param selectedAnswerIndex zero-based answer index, or null if nothing was selected
   */
  void submitAnswer(Integer selectedAnswerIndex);
}
