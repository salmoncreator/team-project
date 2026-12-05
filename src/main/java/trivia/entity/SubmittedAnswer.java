package trivia.entity;

/**
 * Captures a single submitted response for later result review.
 *
 * <p>Question and choice indices are zero-based; correctness is derived from the two answer
 * indices.
 */
public final class SubmittedAnswer {
  private final int questionIndex;
  private final int selectedAnswerIndex;
  private final int correctAnswerIndex;

  /**
   * Creates a record of an answer submitted for a question.
   *
   * @param questionIndex zero-based position of the question
   * @param selectedAnswerIndex zero-based selected choice index
   * @param correctAnswerIndex zero-based correct choice index
   */
  public SubmittedAnswer(int questionIndex, int selectedAnswerIndex, int correctAnswerIndex) {
    this.questionIndex = questionIndex;
    this.selectedAnswerIndex = selectedAnswerIndex;
    this.correctAnswerIndex = correctAnswerIndex;
  }

  /**
   * Returns the answered question position.
   *
   * @return the zero-based question index
   */
  public int getQuestionIndex() {
    return questionIndex;
  }

  /**
   * Returns the participant's submitted choice.
   *
   * @return the zero-based selected choice index
   */
  public int getSelectedAnswerIndex() {
    return selectedAnswerIndex;
  }

  /**
   * Returns the correct choice for this question.
   *
   * @return the zero-based correct choice index
   */
  public int getCorrectAnswerIndex() {
    return correctAnswerIndex;
  }

  /**
   * Compares the submitted choice to the correct one.
   *
   * @return true if the participant selected the correct answer
   */
  public boolean isCorrect() {
    return selectedAnswerIndex == correctAnswerIndex;
  }
}
