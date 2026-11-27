package designpatterns.moonrover;

/**
 * A state of the {@link Rover} in the Moon Rover redesign (<b>State</b> pattern).
 * <p>
 * The rover has seven states: At Rest, and Accelerate / Constant Speed /
 * Decelerate while moving forward or backward. Each concrete state class
 * decides what every pedal action does in that state and moves the rover to
 * its next state. This replaces the original design, where {@code Rover}
 * checked state names with switch/if statements and kept the sub-state in a String.
 * <p>
 * Every action has a default implementation that rejects it, so each state only
 * overrides the actions that are valid in that state.
 *
 * @author Sriya Kandula
 * @version 1.0
 */
public interface RoverState {

    /**
     * Returns the main state the rover is in.
     *
     * @return "At Rest", "Move Forward" or "Move Backward"
     */
    String getName();

    /**
     * Returns the sub-state of a moving rover.
     *
     * @return "Accelerate", "Constant Speed", "Decelerate", or "None" when at rest
     */
    String getSubState();

    /**
     * Handles pressing the right pedal a number of times.
     *
     * @param rover             the rover (context) whose state may change
     * @param numOfTimesPressed how many times the right pedal was pressed
     * @return {@code true} if the action was valid in this state, {@code false} if it was rejected
     */
    default boolean pressRightPedal(Rover rover, int numOfTimesPressed) {
        return reject("pressing the Right Pedal " + numOfTimesPressed + " time(s)");
    }

    /**
     * Handles holding the right pedal down for a number of seconds.
     *
     * @param rover               the rover (context) whose state may change
     * @param numOfSecondsPressed how many seconds the right pedal was held
     * @return {@code true} if the action was valid in this state, {@code false} if it was rejected
     */
    default boolean pressRightPedalForTime(Rover rover, int numOfSecondsPressed) {
        return reject("holding the Right Pedal for " + numOfSecondsPressed + " second(s)");
    }

    /**
     * Handles pressing the left pedal a number of times.
     *
     * @param rover             the rover (context) whose state may change
     * @param numOfTimesPressed how many times the left pedal was pressed
     * @return {@code true} if the action was valid in this state, {@code false} if it was rejected
     */
    default boolean pressLeftPedal(Rover rover, int numOfTimesPressed) {
        return reject("pressing the Left Pedal " + numOfTimesPressed + " time(s)");
    }

    /**
     * Handles holding the left pedal down for a number of seconds.
     *
     * @param rover               the rover (context) whose state may change
     * @param numOfSecondsPressed how many seconds the left pedal was held
     * @return {@code true} if the action was valid in this state, {@code false} if it was rejected
     */
    default boolean pressLeftPedalForTime(Rover rover, int numOfSecondsPressed) {
        return reject("holding the Left Pedal for " + numOfSecondsPressed + " second(s)");
    }

    /**
     * Prints an error for an action that is not allowed in this state.
     * The rover's state does not change.
     *
     * @param action a description of the rejected action
     * @return always {@code false}
     */
    private boolean reject(String action) {
        System.out.println("Error: " + action + " is not allowed in " + this + ". Unable to move.");
        return false;
    }
}
