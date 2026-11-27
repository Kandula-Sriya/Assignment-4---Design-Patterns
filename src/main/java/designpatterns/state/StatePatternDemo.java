package designpatterns.state;

/**
 * Demo class: shows the context's state changing as state actions run.
 *
 * @author Sriya Kandula
 * @version 1.0
 */
public class StatePatternDemo {

    /**
     * Moves the context to the start state and then to the stop state,
     * printing the current state after each change.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        Context context = new Context();

        StartState startState = new StartState();
        startState.doAction(context);
        System.out.println(context.getState().toString());

        StopState stopState = new StopState();
        stopState.doAction(context);
        System.out.println(context.getState().toString());
    }
}
