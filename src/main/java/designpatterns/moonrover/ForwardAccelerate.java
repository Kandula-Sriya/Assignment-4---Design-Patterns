package designpatterns.moonrover;

/**
 * The rover is in the Move Forward state, sub-state Accelerate.
 * <ul>
 * <li>Pressing the right pedal 2 time(s): go to Move Forward - Decelerate State.</li>
 * <li>Holding the right pedal for 5 seconds: go to Move Forward - Constant Speed State.</li>
 * </ul>
 * Every other action is rejected and the state does not change.
 *
 * @author Sriya Kandula
 * @version 1.0
 */
public class ForwardAccelerate implements RoverState {

    /**
     * Returns the main state.
     *
     * @return "Move Forward"
     */
    @Override
    public String getName() {
        return "Move Forward";
    }

    /**
     * Returns the sub-state.
     *
     * @return "Accelerate"
     */
    @Override
    public String getSubState() {
        return "Accelerate";
    }

    /**
     * Pressing the right pedal in the Move Forward - Accelerate state.
     *
     * @param rover the rover whose state changes
     * @param numOfTimesPressed how many times the right pedal was pressed; valid values: 2
     * @return {@code true} if the rover moved to a new state, {@code false} if the action was rejected
     */
    @Override
    public boolean pressRightPedal(Rover rover, int numOfTimesPressed) {
        switch (numOfTimesPressed) {
            case 2:
                System.out.println("Transitioning from Move Forward - Accelerate State to Move Forward - Decelerate State...");
                rover.setState(new ForwardDecelerate());
                return true;
            default:
                System.out.println("Error: In Move Forward - Accelerate State the Right Pedal can only be pressed 2 times. Unable to move.");
                return false;
        }
    }

    /**
     * Holding the right pedal in the Move Forward - Accelerate state.
     *
     * @param rover the rover whose state changes
     * @param numOfSecondsPressed how many seconds the right pedal was held; valid values: 5
     * @return {@code true} if the rover moved to a new state, {@code false} if the action was rejected
     */
    @Override
    public boolean pressRightPedalForTime(Rover rover, int numOfSecondsPressed) {
        switch (numOfSecondsPressed) {
            case 5:
                System.out.println("Transitioning from Move Forward - Accelerate State to Move Forward - Constant Speed State...");
                rover.setState(new ForwardConstantSpeed());
                return true;
            default:
                System.out.println("Error: In Move Forward - Accelerate State the Right Pedal can only be held for 5 seconds. Unable to move.");
                return false;
        }
    }

    /**
     * Returns a readable name for this state.
     *
     * @return "Move Forward - Accelerate State"
     */
    @Override
    public String toString() {
        return "Move Forward - Accelerate State";
    }
}
