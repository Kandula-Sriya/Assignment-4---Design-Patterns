package designpatterns.moonrover;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

/**
 * JUnit tests for {@link ForwardConstantSpeed} (Moon Rover, State pattern).
 *
 * @author Sriya Kandula
 * @version 1.0
 */
public class ForwardConstantSpeedTest {

    /**
     * Creates the test class.
     */
    public ForwardConstantSpeedTest() {
    }

    /**
     * Test of pressRightPedal method, of class ForwardConstantSpeed.
     */
    @Test
    public void testPressRightPedal() {
        ForwardConstantSpeed instance = new ForwardConstantSpeed();
        Rover rover;
        System.out.println("pressRightPedal");

        // negative: this pedal action is never allowed in ForwardConstantSpeed
        rover = new Rover();
        rover.setState(instance);
        assertFalse(instance.pressRightPedal(rover, 1));
        assertSame(instance, rover.getState());

        // negative: an invalid value is rejected and the state does not change
        rover = new Rover();
        rover.setState(instance);
        assertFalse(instance.pressRightPedal(rover, 4));
        assertSame(instance, rover.getState());
    }

    /**
     * Test of pressRightPedalForTime method, of class ForwardConstantSpeed.
     */
    @Test
    public void testPressRightPedalForTime() {
        ForwardConstantSpeed instance = new ForwardConstantSpeed();
        Rover rover;
        System.out.println("pressRightPedalForTime");

        // positive: valid actions move the rover to the next state
        rover = new Rover();
        rover.setState(instance);
        assertTrue(instance.pressRightPedalForTime(rover, 3));
        assertTrue(rover.getState() instanceof ForwardDecelerate);
        rover = new Rover();
        rover.setState(instance);
        assertTrue(instance.pressRightPedalForTime(rover, 5));
        assertTrue(rover.getState() instanceof ForwardAccelerate);

        // negative: an invalid value is rejected and the state does not change
        rover = new Rover();
        rover.setState(instance);
        assertFalse(instance.pressRightPedalForTime(rover, 4));
        assertSame(instance, rover.getState());
    }

    /**
     * Test of pressLeftPedal method, of class ForwardConstantSpeed.
     */
    @Test
    public void testPressLeftPedal() {
        ForwardConstantSpeed instance = new ForwardConstantSpeed();
        Rover rover;
        System.out.println("pressLeftPedal");

        // negative: this pedal action is never allowed in ForwardConstantSpeed
        rover = new Rover();
        rover.setState(instance);
        assertFalse(instance.pressLeftPedal(rover, 1));
        assertSame(instance, rover.getState());

        // negative: an invalid value is rejected and the state does not change
        rover = new Rover();
        rover.setState(instance);
        assertFalse(instance.pressLeftPedal(rover, 4));
        assertSame(instance, rover.getState());
    }

    /**
     * Test of pressLeftPedalForTime method, of class ForwardConstantSpeed.
     */
    @Test
    public void testPressLeftPedalForTime() {
        ForwardConstantSpeed instance = new ForwardConstantSpeed();
        Rover rover;
        System.out.println("pressLeftPedalForTime");

        // negative: this pedal action is never allowed in ForwardConstantSpeed
        rover = new Rover();
        rover.setState(instance);
        assertFalse(instance.pressLeftPedalForTime(rover, 1));
        assertSame(instance, rover.getState());

        // negative: an invalid value is rejected and the state does not change
        rover = new Rover();
        rover.setState(instance);
        assertFalse(instance.pressLeftPedalForTime(rover, 4));
        assertSame(instance, rover.getState());
    }
}
