package designpatterns.state;

/**
 * A state of the {@link Context} in the <b>State</b> design pattern (behavioral).
 * <p>
 * Each concrete state class implements the behavior that belongs to that
 * state, so the context's behavior changes when its state object changes,
 * without any if/else chains in the context.
 *
 * @author Sriya Kandula
 * @version 1.0
 */
public interface State {

    /**
     * Performs this state's action and makes it the context's current state.
     *
     * @param context the context whose state is being changed; must not be null
     */
    void doAction(Context context);
}
