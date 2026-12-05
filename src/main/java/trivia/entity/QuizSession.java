package trivia.entity;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Tracks the progress, score, and responses for one in-progress quiz attempt.
 *
 * <p>Each accepted answer advances the session by exactly one question.
 */
public final class QuizSession {
  private final Participant participant;
  private final Quiz quiz;
  private final List<SubmittedAnswer> answers = new ArrayList<>();
  private int currentQuestionIndex;
  private int score;

  /**
   * Starts an attempt for one participant and quiz.
   *
   * @param participant the quiz taker
   * @param quiz the quiz to attempt
   * @throws IllegalArgumentException if either argument is null
   */
  public QuizSession(Participant participant, Quiz quiz) {
    if (participant == null || quiz == null) {
      throw new IllegalArgumentException("Participant and quiz are required.");
    }
    this.participant = participant;
    this.quiz = quiz;
  }

  /**
   * Scores the current answer, stores it, and advances to the next question.
   *
   * @param answerIndex zero-based index of the submitted choice
   * @return true if the choice was correct
   * @throws IllegalArgumentException if the choice index is invalid
   * @throws IllegalStateException if the session is already complete
   */
  public boolean submitAnswer(int answerIndex) {
    if (isComplete()) {
      throw new IllegalStateException("The quiz is already complete.");
    }
    Question question = getCurrentQuestion();
    if (answerIndex < 0 || answerIndex >= question.getAnswerChoices().size()) {
      throw new IllegalArgumentException("Select one of the displayed answers.");
    }
    boolean correct = question.isCorrect(answerIndex);
    answers.add(
        new SubmittedAnswer(currentQuestionIndex, answerIndex, question.getCorrectAnswerIndex()));
    if (correct) {
      score++;
    }
    currentQuestionIndex++;
    return correct;
  }

  /**
   * Returns the question awaiting a response.
   *
   * @return the current unanswered question
   * @throws IllegalStateException if no questions remain
   */
  public Question getCurrentQuestion() {
    if (isComplete()) {
      throw new IllegalStateException("There are no more questions.");
    }
    return quiz.getQuestion(currentQuestionIndex);
  }

  /**
   * Checks whether every question has an answer.
   *
   * @return true after the last answer is submitted
   */
  public boolean isComplete() {
    return currentQuestionIndex == quiz.getQuestionCount();
  }

  /**
   * Returns the number of correct answers submitted so far.
   *
   * @return the current score
   */
  public int getScore() {
    return score;
  }

  /**
   * Returns how many questions have been answered.
   *
   * @return the number of submitted answers
   */
  public int getAnsweredCount() {
    return currentQuestionIndex;
  }

  /**
   * Returns the participant associated with this attempt.
   *
   * @return the quiz taker
   */
  public Participant getParticipant() {
    return participant;
  }

  /**
   * Returns the quiz being attempted.
   *
   * @return the quiz
   */
  public Quiz getQuiz() {
    return quiz;
  }

  /**
   * Creates a completed result with the score and per-question responses.
   *
   * @return a result with a newly generated unique attempt ID
   * @throws IllegalStateException if any questions remain unanswered
   */
  public QuizResult createResult() {
    if (!isComplete()) {
      throw new IllegalStateException("Cannot record an incomplete quiz.");
    }
    return new QuizResult(
        UUID.randomUUID().toString(),
        participant.getName(),
        quiz.getId(),
        quiz.getTitle(),
        score,
        quiz.getQuestionCount(),
        answers);
  }
}
