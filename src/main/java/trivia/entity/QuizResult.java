package trivia.entity;

import java.util.List;
import java.util.Objects;

/**
 * Immutable summary of a completed quiz attempt.
 *
 * <p>Stores identity, final score, and detailed answer records for later review.
 */
public final class QuizResult {
  private final String resultId;
  private final String participantName;
  private final String quizId;
  private final String quizTitle;
  private final int score;
  private final int totalQuestions;
  private final List<SubmittedAnswer> answers;

  /**
   * Creates a saved result for an individual quiz attempt.
   *
   * @param resultId unique identifier for this attempt
   * @param participantName name of the participant
   * @param quizId identifier of the completed quiz
   * @param quizTitle display title of the completed quiz
   * @param score number of correct answers
   * @param totalQuestions total number of questions in the quiz
   * @param answers per-question submissions
   * @throws NullPointerException if required text or the answer list is null
   * @throws IllegalArgumentException if the score or total is invalid
   */
  public QuizResult(
      String resultId,
      String participantName,
      String quizId,
      String quizTitle,
      int score,
      int totalQuestions,
      List<SubmittedAnswer> answers) {
    this.resultId = Objects.requireNonNull(resultId, "Result ID is required.");
    this.participantName = Objects.requireNonNull(participantName, "Participant name is required.");
    this.quizId = Objects.requireNonNull(quizId, "Quiz ID is required.");
    this.quizTitle = Objects.requireNonNull(quizTitle, "Quiz title is required.");
    if (totalQuestions < 0 || score < 0 || score > totalQuestions) {
      throw new IllegalArgumentException("Invalid score or question count.");
    }
    this.score = score;
    this.totalQuestions = totalQuestions;
    this.answers = List.copyOf(Objects.requireNonNull(answers, "Answers are required."));
  }

  /**
   * Returns the unique attempt identifier.
   *
   * @return the result ID
   */
  public String getResultId() {
    return resultId;
  }

  /**
   * Returns the name recorded for this attempt.
   *
   * @return the participant name
   */
  public String getParticipantName() {
    return participantName;
  }

  /**
   * Returns the identifier of the completed quiz.
   *
   * @return the quiz ID
   */
  public String getQuizId() {
    return quizId;
  }

  /**
   * Returns the title recorded for the completed quiz.
   *
   * @return the quiz title
   */
  public String getQuizTitle() {
    return quizTitle;
  }

  /**
   * Returns the final number of correct answers.
   *
   * @return the final score
   */
  public int getScore() {
    return score;
  }

  /**
   * Returns the number of quiz questions.
   *
   * @return the total question count
   */
  public int getTotalQuestions() {
    return totalQuestions;
  }

  /**
   * Returns immutable answer details in submission order.
   *
   * @return the saved answer records
   */
  public List<SubmittedAnswer> getAnswers() {
    return answers;
  }
}
