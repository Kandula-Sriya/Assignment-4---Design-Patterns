package designpatterns.state;

/**
 * Concrete "start" state of the player in the State pattern example.
 *
 * @author Sriya Kandula
 * @version 1.0
 */
public class StartState implements State {

    /**
     * Message printed when the context enters this state.
     * <p>
     * Rationale: a constant keeps the text in one place and lets tests verify it.
     */
    public static final String MESSAGE = "Player is in start state";

    /**
     * Prints {@link #MESSAGE} and sets this object as the context's state.
     *
     * @param context the context that moves into the start state
     */
    @Override
    public void doAction(Context context) {
        System.out.println(MESSAGE);
        context.setState(this);
    }

    /**
     * Returns a readable name for this state.
     *
     * @return "Start State"
     */
    @Override
    public String toString() {
        return "Start State";
    }
}
