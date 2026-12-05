package trivia.use_case.take_quiz;

import java.util.List;
import java.util.Objects;

/**
 * Read-only snapshot sent from the take-quiz use case to the presentation layer.
 *
 * <p>For a finished attempt, the question text and choices are empty.
 */
public final class QuizOutputData {
  private final String participantName;
  private final String quizTitle;
  private final int answeredCount;
  private final int totalQuestions;
  private final int score;
  private final String questionText;
  private final List<String> answerChoices;
  private final boolean finished;
  private final boolean resultSaved;
  private final String statusMessage;

  /**
   * Creates the presentation data describing the current attempt.
   *
   * @param participantName name of the quiz taker
   * @param quizTitle title of the selected quiz
   * @param answeredCount number of questions already submitted
   * @param totalQuestions number of questions in the quiz
   * @param score number of correct responses
   * @param questionText current question prompt, or empty after completion
   * @param answerChoices available choices, or empty after completion
   * @param finished whether the attempt has ended
   * @param resultSaved whether the final result was persisted
   * @param statusMessage message describing the latest action
   * @throws NullPointerException if the answer choice list is null
   */
  public QuizOutputData(
      String participantName,
      String quizTitle,
      int answeredCount,
      int totalQuestions,
      int score,
      String questionText,
      List<String> answerChoices,
      boolean finished,
      boolean resultSaved,
      String statusMessage) {
    this.participantName = participantName;
    this.quizTitle = quizTitle;
    this.answeredCount = answeredCount;
    this.totalQuestions = totalQuestions;
    this.score = score;
    this.questionText = questionText;
    this.answerChoices =
        List.copyOf(Objects.requireNonNull(answerChoices, "Answer choices are required."));
    this.finished = finished;
    this.resultSaved = resultSaved;
    this.statusMessage = statusMessage;
  }

  /**
   * Returns the participant's name.
   *
   * @return the participant name
   */
  public String getParticipantName() {
    return participantName;
  }

  /**
   * Returns the selected quiz title.
   *
   * @return the quiz title
   */
  public String getQuizTitle() {
    return quizTitle;
  }

  /**
   * Returns the number of submitted answers.
   *
   * @return the answered-question count
   */
  public int getAnsweredCount() {
    return answeredCount;
  }

  /**
   * Returns the total number of questions.
   *
   * @return the total question count
   */
  public int getTotalQuestions() {
    return totalQuestions;
  }

  /**
   * Returns the score achieved so far.
   *
   * @return the correct-answer count
   */
  public int getScore() {
    return score;
  }

  /**
   * Returns the current prompt when the quiz is ongoing.
   *
   * @return the current question or an empty string
   */
  public String getQuestionText() {
    return questionText;
  }

  /**
   * Returns the answers available for the current question.
   *
   * @return an immutable list of choices
   */
  public List<String> getAnswerChoices() {
    return answerChoices;
  }

  /**
   * Reports whether the quiz attempt is complete.
   *
   * @return true if there are no more questions
   */
  public boolean isFinished() {
    return finished;
  }

  /**
   * Reports whether the completed result was successfully recorded.
   *
   * @return true when the result was saved
   */
  public boolean isResultSaved() {
    return resultSaved;
  }

  /**
   * Returns user-facing feedback for the last action.
   *
   * @return the status text
   */
  public String getStatusMessage() {
    return statusMessage;
  }
}
