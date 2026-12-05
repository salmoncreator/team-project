package trivia.interface_adapter.take_quiz;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import trivia.use_case.take_quiz.QuizOutputData;

/** Observable take-quiz UI state shared between the presenter and Swing view. */
public final class QuizViewModel {
  private final PropertyChangeSupport changes = new PropertyChangeSupport(this);
  private QuizOutputData state;

  /** Creates an empty observable view model. */
  public QuizViewModel() {}

  /**
   * Registers a listener for state and error notifications.
   *
   * @param listener observer of view-model property changes
   */
  public void addPropertyChangeListener(PropertyChangeListener listener) {
    changes.addPropertyChangeListener(listener);
  }

  /**
   * Updates the current state and fires a state-change event.
   *
   * @param nextState new output data from the use case
   */
  public void setState(QuizOutputData nextState) {
    state = nextState;
    // A null old value always notifies the view, even when contents repeat.
    changes.firePropertyChange("state", null, nextState);
  }

  /**
   * Returns the most recently published quiz state.
   *
   * @return latest state, or null before a quiz starts
   */
  public QuizOutputData getState() {
    return state;
  }

  /**
   * Fires an error event without replacing the current state.
   *
   * @param error message for the view to display
   */
  public void showError(String error) {
    changes.firePropertyChange("error", null, error);
  }
}
