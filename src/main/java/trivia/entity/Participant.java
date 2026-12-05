package trivia.entity;

/**
 * Identifies the person taking a quiz.
 *
 * <p>The name is trimmed and must contain at least one non-whitespace character.
 */
public final class Participant {
  private final String name;

  /**
   * Creates a participant with a validated display name.
   *
   * @param name name entered by the quiz taker
   * @throws IllegalArgumentException if the name is null or blank
   */
  public Participant(String name) {
    if (name == null || name.isBlank()) {
      throw new IllegalArgumentException("Participant name must not be empty.");
    }
    this.name = name.trim();
  }

  /**
   * Returns the trimmed participant name.
   *
   * @return the participant name
   */
  public String getName() {
    return name;
  }
}
