package designpatterns.moonrover;

/**
 * The rover is in the Move Backward state, sub-state Constant Speed.
 * <ul>
 * <li>Pressing the left pedal 1 time(s): go to Move Backward - Decelerate State.</li>
 * <li>Holding the left pedal for 3 seconds: go to Move Backward - Accelerate State.</li>
 * </ul>
 * Every other action is rejected and the state does not change.
 *
 * @author Sriya Kandula
 * @version 1.0
 */
public class BackwardConstantSpeed implements RoverState {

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
     * @return "Constant Speed"
     */
    @Override
    public String getSubState() {
        return "Constant Speed";
    }

    /**
     * Pressing the left pedal in the Move Backward - Constant Speed state.
     *
     * @param rover the rover whose state changes
     * @param numOfTimesPressed how many times the left pedal was pressed; valid values: 1
     * @return {@code true} if the rover moved to a new state, {@code false} if the action was rejected
     */
    @Override
    public boolean pressLeftPedal(Rover rover, int numOfTimesPressed) {
        switch (numOfTimesPressed) {
            case 1:
                System.out.println("Transitioning from Move Backward - Constant Speed State to Move Backward - Decelerate State...");
                rover.setState(new BackwardDecelerate());
                return true;
            default:
                System.out.println("Error: In Move Backward - Constant Speed State the Left Pedal can only be pressed 1 times. Unable to move.");
                return false;
        }
    }

    /**
     * Holding the left pedal in the Move Backward - Constant Speed state.
     *
     * @param rover the rover whose state changes
     * @param numOfSecondsPressed how many seconds the left pedal was held; valid values: 3
     * @return {@code true} if the rover moved to a new state, {@code false} if the action was rejected
     */
    @Override
    public boolean pressLeftPedalForTime(Rover rover, int numOfSecondsPressed) {
        switch (numOfSecondsPressed) {
            case 3:
                System.out.println("Transitioning from Move Backward - Constant Speed State to Move Backward - Accelerate State...");
                rover.setState(new BackwardAccelerate());
                return true;
            default:
                System.out.println("Error: In Move Backward - Constant Speed State the Left Pedal can only be held for 3 seconds. Unable to move.");
                return false;
        }
    }

    /**
     * Returns a readable name for this state.
     *
     * @return "Move Backward - Constant Speed State"
     */
    @Override
    public String toString() {
        return "Move Backward - Constant Speed State";
    }
}
