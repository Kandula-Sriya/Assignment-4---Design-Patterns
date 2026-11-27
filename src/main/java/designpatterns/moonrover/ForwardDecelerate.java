package designpatterns.moonrover;

/**
 * The rover is in the Move Forward state, sub-state Decelerate.
 * <ul>
 * <li>Pressing the right pedal 2 time(s): go to Move Forward - Accelerate State.</li>
 * <li>Pressing the right pedal 3 time(s): go to At Rest State.</li>
 * <li>Holding the right pedal for 3 seconds: go to Move Forward - Constant Speed State.</li>
 * </ul>
 * Every other action is rejected and the state does not change.
 *
 * @author Sriya Kandula
 * @version 1.0
 */
public class ForwardDecelerate implements RoverState {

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
     * @return "Decelerate"
     */
    @Override
    public String getSubState() {
        return "Decelerate";
    }

    /**
     * Pressing the right pedal in the Move Forward - Decelerate state.
     *
     * @param rover the rover whose state changes
     * @param numOfTimesPressed how many times the right pedal was pressed; valid values: 2, 3
     * @return {@code true} if the rover moved to a new state, {@code false} if the action was rejected
     */
    @Override
    public boolean pressRightPedal(Rover rover, int numOfTimesPressed) {
        switch (numOfTimesPressed) {
            case 2:
                System.out.println("Transitioning from Move Forward - Decelerate State to Move Forward - Accelerate State...");
                rover.setState(new ForwardAccelerate());
                return true;
            case 3:
                System.out.println("Transitioning from Move Forward - Decelerate State to At Rest State...");
                rover.setState(new AtRest());
                return true;
            default:
                System.out.println("Error: In Move Forward - Decelerate State the Right Pedal can only be pressed 2 or 3 times. Unable to move.");
                return false;
        }
    }

    /**
     * Holding the right pedal in the Move Forward - Decelerate state.
     *
     * @param rover the rover whose state changes
     * @param numOfSecondsPressed how many seconds the right pedal was held; valid values: 3
     * @return {@code true} if the rover moved to a new state, {@code false} if the action was rejected
     */
    @Override
    public boolean pressRightPedalForTime(Rover rover, int numOfSecondsPressed) {
        switch (numOfSecondsPressed) {
            case 3:
                System.out.println("Transitioning from Move Forward - Decelerate State to Move Forward - Constant Speed State...");
                rover.setState(new ForwardConstantSpeed());
                return true;
            default:
                System.out.println("Error: In Move Forward - Decelerate State the Right Pedal can only be held for 3 seconds. Unable to move.");
                return false;
        }
    }

    /**
     * Returns a readable name for this state.
     *
     * @return "Move Forward - Decelerate State"
     */
    @Override
    public String toString() {
        return "Move Forward - Decelerate State";
    }
}
