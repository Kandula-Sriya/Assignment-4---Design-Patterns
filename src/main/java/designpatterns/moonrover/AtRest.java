package designpatterns.moonrover;

/**
 * The rover is standing still.
 * <ul>
 * <li>Press the right pedal once: start moving forward (Accelerate).</li>
 * <li>Hold the left pedal for 5 seconds: start moving backward (Accelerate).</li>
 * </ul>
 * Every other action is rejected.
 *
 * @author Sriya Kandula
 * @version 1.0
 */
public class AtRest implements RoverState {

    /**
     * Returns the main state.
     *
     * @return "At Rest"
     */
    @Override
    public String getName() {
        return "At Rest";
    }

    /**
     * Returns the sub-state; a rover at rest has none.
     *
     * @return "None"
     */
    @Override
    public String getSubState() {
        return "None";
    }

    /**
     * Pressing the right pedal once starts moving forward.
     *
     * @param rover             the rover whose state changes
     * @param numOfTimesPressed must be 1
     * @return {@code true} if the rover started moving forward
     */
    @Override
    public boolean pressRightPedal(Rover rover, int numOfTimesPressed) {
        if (numOfTimesPressed != 1) {
            System.out.println("Error: Can only press Right Pedal once when in At Rest State. Unable to move.");
            return false;
        }
        System.out.println("Transitioning from At Rest State to Move Forward - Accelerate State...");
        rover.setState(new ForwardAccelerate());
        return true;
    }

    /**
     * Holding the left pedal for 5 seconds starts moving backward.
     *
     * @param rover               the rover whose state changes
     * @param numOfSecondsPressed must be 5
     * @return {@code true} if the rover started moving backward
     */
    @Override
    public boolean pressLeftPedalForTime(Rover rover, int numOfSecondsPressed) {
        if (numOfSecondsPressed != 5) {
            System.out.println("Error: Must press Left Pedal for 5 seconds when in At Rest State. Unable to move.");
            return false;
        }
        System.out.println("Transitioning from At Rest State to Move Backward - Accelerate State...");
        rover.setState(new BackwardAccelerate());
        return true;
    }

    /**
     * Returns a readable name for this state.
     *
     * @return "At Rest State"
     */
    @Override
    public String toString() {
        return "At Rest State";
    }
}
