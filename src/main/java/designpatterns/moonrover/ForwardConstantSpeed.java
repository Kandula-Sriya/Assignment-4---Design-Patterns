package designpatterns.moonrover;

/**
 * The rover is in the Move Forward state, sub-state Constant Speed.
 * <ul>
 * <li>Holding the right pedal for 3 seconds: go to Move Forward - Decelerate State.</li>
 * <li>Holding the right pedal for 5 seconds: go to Move Forward - Accelerate State.</li>
 * </ul>
 * Every other action is rejected and the state does not change.
 *
 * @author Sriya Kandula
 * @version 1.0
 */
public class ForwardConstantSpeed implements RoverState {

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
     * @return "Constant Speed"
     */
    @Override
    public String getSubState() {
        return "Constant Speed";
    }

    /**
     * Holding the right pedal in the Move Forward - Constant Speed state.
     *
     * @param rover the rover whose state changes
     * @param numOfSecondsPressed how many seconds the right pedal was held; valid values: 3, 5
     * @return {@code true} if the rover moved to a new state, {@code false} if the action was rejected
     */
    @Override
    public boolean pressRightPedalForTime(Rover rover, int numOfSecondsPressed) {
        switch (numOfSecondsPressed) {
            case 3:
                System.out.println("Transitioning from Move Forward - Constant Speed State to Move Forward - Decelerate State...");
                rover.setState(new ForwardDecelerate());
                return true;
            case 5:
                System.out.println("Transitioning from Move Forward - Constant Speed State to Move Forward - Accelerate State...");
                rover.setState(new ForwardAccelerate());
                return true;
            default:
                System.out.println("Error: In Move Forward - Constant Speed State the Right Pedal can only be held for 3 or 5 seconds. Unable to move.");
                return false;
        }
    }

    /**
     * Returns a readable name for this state.
     *
     * @return "Move Forward - Constant Speed State"
     */
    @Override
    public String toString() {
        return "Move Forward - Constant Speed State";
    }
}
