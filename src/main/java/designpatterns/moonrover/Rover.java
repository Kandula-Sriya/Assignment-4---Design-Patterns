package designpatterns.moonrover;

/**
 * The Moon Rover: the <b>Context</b> of the State pattern.
 * <p>
 * The rover does not decide anything itself: every pedal action is passed to
 * its current {@link RoverState}, which performs the action and sets the
 * rover's next state. Adding a new state therefore needs no change to this class.
 *
 * @author Sriya Kandula
 * @version 1.0
 */
public class Rover {

    /**
     * The state the rover is currently in.
     * <p>
     * Rationale: holding the state as an object lets the behavior of every pedal
     * action change with the state, without switch/if statements on state names.
     * A new rover starts at rest.
     */
    private RoverState state;

    /**
     * Creates a rover in the {@link AtRest} state.
     */
    public Rover() {
        state = new AtRest();
    }

    /**
     * Changes the rover's current state. Called by the state classes.
     *
     * @param state the new state of the rover
     */
    public void setState(RoverState state) {
        this.state = state;
    }

    /**
     * Returns the rover's current state.
     *
     * @return the current {@link RoverState}
     */
    public RoverState getState() {
        return state;
    }

    /**
     * Presses the right pedal a number of times.
     *
     * @param numOfTimesPressed how many times the right pedal is pressed
     * @return {@code true} if the current state accepted the action
     */
    public boolean pressRightPedal(int numOfTimesPressed) {
        return state.pressRightPedal(this, numOfTimesPressed);
    }

    /**
     * Holds the right pedal down for a number of seconds.
     *
     * @param numOfSecondsPressed how many seconds the right pedal is held
     * @return {@code true} if the current state accepted the action
     */
    public boolean pressRightPedalForTime(int numOfSecondsPressed) {
        return state.pressRightPedalForTime(this, numOfSecondsPressed);
    }

    /**
     * Presses the left pedal a number of times.
     *
     * @param numOfTimesPressed how many times the left pedal is pressed
     * @return {@code true} if the current state accepted the action
     */
    public boolean pressLeftPedal(int numOfTimesPressed) {
        return state.pressLeftPedal(this, numOfTimesPressed);
    }

    /**
     * Holds the left pedal down for a number of seconds.
     *
     * @param numOfSecondsPressed how many seconds the left pedal is held
     * @return {@code true} if the current state accepted the action
     */
    public boolean pressLeftPedalForTime(int numOfSecondsPressed) {
        return state.pressLeftPedalForTime(this, numOfSecondsPressed);
    }

    /**
     * Returns the rover's state and sub-state as text.
     *
     * @return for example "Current State: Move Forward, SubState: Accelerate"
     */
    public String getStateAndSubState() {
        return "Current State: " + state.getName() + ", SubState: " + state.getSubState();
    }
}
