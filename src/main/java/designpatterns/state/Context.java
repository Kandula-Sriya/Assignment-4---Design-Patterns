package designpatterns.state;

/**
 * Context of the <b>State</b> pattern: the object whose behavior depends on
 * the {@link State} it currently holds.
 *
 * @author Sriya Kandula
 * @version 1.0
 */
public class Context {

    /**
     * The current state of the context.
     * <p>
     * Rationale: holding the state as an object (instead of a flag or enum)
     * lets each state class carry its own behavior. It starts as {@code null}
     * because no state has been entered yet.
     */
    private State state;

    /**
     * Creates a context with no state yet.
     */
    public Context() {
        state = null;
    }

    /**
     * Changes the current state.
     *
     * @param state the new state of the context
     */
    public void setState(State state) {
        this.state = state;
    }

    /**
     * Returns the current state.
     *
     * @return the current {@link State}, or {@code null} if none has been set
     */
    public State getState() {
        return state;
    }
}
