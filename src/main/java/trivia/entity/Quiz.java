package trivia.entity;

import java.util.List;

/**
 * An immutable named quiz containing one or more questions.
 *
 * <p>A quiz has a stable identifier so editing can replace its stored version.
 */
public final class Quiz {
  private final String id;
  private final String title;
  private final List<Question> questions;

  /**
   * Creates a quiz and copies its ordered questions.
   *
   * @param id nonblank stable identifier
   * @param title nonblank display title
   * @param questions nonempty ordered list of nonnull questions
   * @throws IllegalArgumentException if any required quiz data is invalid
   */
  public Quiz(String id, String title, List<Question> questions) {
    if (id == null || id.isBlank() || title == null || title.isBlank()) {
      throw new IllegalArgumentException("Quiz ID and title are required.");
    }
    if (questions == null || questions.isEmpty()) {
      throw new IllegalArgumentException("A quiz must contain at least one question.");
    }
    for (Question question : questions) {
      if (question == null) {
        throw new IllegalArgumentException("Quiz questions must not be null.");
      }
    }
    this.id = id;
    this.title = title;
    this.questions = List.copyOf(questions);
  }

  /**
   * Returns the stable identifier used for lookup and saving.
   *
   * @return the quiz identifier
   */
  public String getId() {
    return id;
  }

  /**
   * Returns the title shown to quiz takers.
   *
   * @return the quiz title
   */
  public String getTitle() {
    return title;
  }

  /**
   * Returns a question in quiz order.
   *
   * @param index zero-based question index
   * @return the question at that position
   * @throws IndexOutOfBoundsException if the index is outside the quiz
   */
  public Question getQuestion(int index) {
    return questions.get(index);
  }

  /**
   * Counts questions in the quiz.
   *
   * @return number of questions
   */
  public int getQuestionCount() {
    return questions.size();
  }
}
