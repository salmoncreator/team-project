package trivia.entity;

import java.util.List;

/**
 * An immutable multiple-choice question with exactly one correct choice.
 *
 * <p>Choice positions are zero-based, and the constructor defensively copies the choices.
 */
public final class Question {
  private final String questionText;
  private final List<String> answerChoices;
  private final int correctAnswerIndex;

  /**
   * Creates a validated multiple-choice question.
   *
   * @param questionText nonblank text of the question
   * @param answerChoices two or more nonblank answer choices
   * @param correctAnswerIndex zero-based index of the correct choice
   * @throws IllegalArgumentException if the prompt, choices, or correct index is invalid
   */
  public Question(String questionText, List<String> answerChoices, int correctAnswerIndex) {
    if (questionText == null || questionText.isBlank()) {
      throw new IllegalArgumentException("Question text must not be empty.");
    }
    if (answerChoices == null || answerChoices.size() < 2) {
      throw new IllegalArgumentException("A question must have at least two choices.");
    }
    for (String choice : answerChoices) {
      if (choice == null || choice.isBlank()) {
        throw new IllegalArgumentException("Answer choices must not be empty.");
      }
    }
    if (correctAnswerIndex < 0 || correctAnswerIndex >= answerChoices.size()) {
      throw new IllegalArgumentException("Correct answer index is out of range.");
    }
    this.questionText = questionText;
    this.answerChoices = List.copyOf(answerChoices);
    this.correctAnswerIndex = correctAnswerIndex;
  }

  /**
   * Returns the displayed question prompt.
   *
   * @return the question text
   */
  public String getQuestionText() {
    return questionText;
  }

  /**
   * Returns the immutable list of available answers.
   *
   * @return the answer choices in displayed order
   */
  public List<String> getAnswerChoices() {
    return answerChoices;
  }

  /**
   * Returns the index of the correct answer.
   *
   * @return the zero-based correct-choice index
   */
  public int getCorrectAnswerIndex() {
    return correctAnswerIndex;
  }

  /**
   * Checks whether a selected choice matches the correct choice.
   *
   * @param answerIndex zero-based index of the selected answer
   * @return true if the selection matches the correct answer
   */
  public boolean isCorrect(int answerIndex) {
    return answerIndex == correctAnswerIndex;
  }
}
