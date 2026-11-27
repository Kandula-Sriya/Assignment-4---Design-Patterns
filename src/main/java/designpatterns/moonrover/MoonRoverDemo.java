package designpatterns.moonrover;

/**
 * Demo of the Moon Rover redesigned with the State pattern. It drives the rover
 * through the same sequence as the original Moon Rover main method.
 *
 * @author Sriya Kandula
 * @version 1.0
 */
public class MoonRoverDemo {

    /**
     * Drives the rover forward, back to rest, then backward and back to rest,
     * printing the state after every action (including two rejected actions).
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        Rover rover = new Rover();
        System.out.println(rover.getStateAndSubState());

        // Move Forward
        rover.pressRightPedal(1);          // At Rest -> Forward Accelerate
        System.out.println(rover.getStateAndSubState());
        rover.pressRightPedalForTime(5);   // -> Constant Speed
        System.out.println(rover.getStateAndSubState());
        rover.pressRightPedalForTime(3);   // -> Decelerate
        System.out.println(rover.getStateAndSubState());
        rover.pressRightPedal(2);          // -> Accelerate
        System.out.println(rover.getStateAndSubState());
        rover.pressRightPedal(3);          // Error: not allowed while accelerating
        System.out.println(rover.getStateAndSubState());
        rover.pressRightPedal(2);          // -> Decelerate
        System.out.println(rover.getStateAndSubState());
        rover.pressRightPedal(3);          // -> At Rest
        System.out.println(rover.getStateAndSubState());

        // Move Backward
        rover.pressLeftPedalForTime(5);    // At Rest -> Backward Accelerate
        System.out.println(rover.getStateAndSubState());
        rover.pressLeftPedalForTime(3);    // -> Constant Speed
        System.out.println(rover.getStateAndSubState());
        rover.pressLeftPedal(1);           // -> Decelerate
        System.out.println(rover.getStateAndSubState());
        rover.pressLeftPedal(2);           // -> Accelerate
        System.out.println(rover.getStateAndSubState());
        rover.pressLeftPedal(3);           // Error: not allowed while accelerating
        System.out.println(rover.getStateAndSubState());
        rover.pressLeftPedal(2);           // -> Decelerate
        System.out.println(rover.getStateAndSubState());
        rover.pressLeftPedal(3);           // -> At Rest
        System.out.println(rover.getStateAndSubState());
    }
}
