package designpatterns.moonrover;

/**
 * The rover is in the Move Backward state, sub-state Decelerate.
 * <ul>
 * <li>Pressing the left pedal 1 time(s): go to Move Backward - Constant Speed State.</li>
 * <li>Pressing the left pedal 2 time(s): go to Move Backward - Accelerate State.</li>
 * <li>Pressing the left pedal 3 time(s): go to At Rest State.</li>
 * </ul>
 * Every other action is rejected and the state does not change.
 *
 * @author Sriya Kandula
 * @version 1.0
 */
public class BackwardDecelerate implements RoverState {

    /**
     * Returns the main state.
     *
     * @return "Move Backward"
     */
    @Override
    public String getName() {
        return "Move Backward";
    }

    /**
     * Returns the sub-state.
     *
     * @return "Decelerate"
     */
    @Override
    public String getSubState() {
        return "Decelerate";
    }

    /**
     * Pressing the left pedal in the Move Backward - Decelerate state.
     *
     * @param rover the rover whose state changes
     * @param numOfTimesPressed how many times the left pedal was pressed; valid values: 1, 2, 3
     * @return {@code true} if the rover moved to a new state, {@code false} if the action was rejected
     */
    @Override
    public boolean pressLeftPedal(Rover rover, int numOfTimesPressed) {
        switch (numOfTimesPressed) {
            case 1:
                System.out.println("Transitioning from Move Backward - Decelerate State to Move Backward - Constant Speed State...");
                rover.setState(new BackwardConstantSpeed());
                return true;
            case 2:
                System.out.println("Transitioning from Move Backward - Decelerate State to Move Backward - Accelerate State...");
                rover.setState(new BackwardAccelerate());
                return true;
            case 3:
                System.out.println("Transitioning from Move Backward - Decelerate State to At Rest State...");
                rover.setState(new AtRest());
                return true;
            default:
                System.out.println("Error: In Move Backward - Decelerate State the Left Pedal can only be pressed 1 or 2 or 3 times. Unable to move.");
                return false;
        }
    }

    /**
     * Returns a readable name for this state.
     *
     * @return "Move Backward - Decelerate State"
     */
    @Override
    public String toString() {
        return "Move Backward - Decelerate State";
    }
}
