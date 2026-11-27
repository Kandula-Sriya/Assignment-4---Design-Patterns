package designpatterns.moonrover;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

/**
 * JUnit tests for {@link ForwardDecelerate} (Moon Rover, State pattern).
 *
 * @author Sriya Kandula
 * @version 1.0
 */
public class ForwardDecelerateTest {

    /**
     * Creates the test class.
     */
    public ForwardDecelerateTest() {
    }

    /**
     * Test of pressRightPedal method, of class ForwardDecelerate.
     */
    @Test
    public void testPressRightPedal() {
        ForwardDecelerate instance = new ForwardDecelerate();
        Rover rover;
        System.out.println("pressRightPedal");

        // positive: valid actions move the rover to the next state
        rover = new Rover();
        rover.setState(instance);
        assertTrue(instance.pressRightPedal(rover, 2));
        assertTrue(rover.getState() instanceof ForwardAccelerate);
        rover = new Rover();
        rover.setState(instance);
        assertTrue(instance.pressRightPedal(rover, 3));
        assertTrue(rover.getState() instanceof AtRest);

        // negative: an invalid value is rejected and the state does not change
        rover = new Rover();
        rover.setState(instance);
        assertFalse(instance.pressRightPedal(rover, 4));
        assertSame(instance, rover.getState());
    }

    /**
     * Test of pressRightPedalForTime method, of class ForwardDecelerate.
     */
    @Test
    public void testPressRightPedalForTime() {
        ForwardDecelerate instance = new ForwardDecelerate();
        Rover rover;
        System.out.println("pressRightPedalForTime");

        // positive: valid actions move the rover to the next state
        rover = new Rover();
        rover.setState(instance);
        assertTrue(instance.pressRightPedalForTime(rover, 3));
        assertTrue(rover.getState() instanceof ForwardConstantSpeed);

        // negative: an invalid value is rejected and the state does not change
        rover = new Rover();
        rover.setState(instance);
        assertFalse(instance.pressRightPedalForTime(rover, 4));
        assertSame(instance, rover.getState());
    }

    /**
     * Test of pressLeftPedal method, of class ForwardDecelerate.
     */
    @Test
    public void testPressLeftPedal() {
        ForwardDecelerate instance = new ForwardDecelerate();
        Rover rover;
        System.out.println("pressLeftPedal");

        // negative: this pedal action is never allowed in ForwardDecelerate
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
     * Test of pressLeftPedalForTime method, of class ForwardDecelerate.
     */
    @Test
    public void testPressLeftPedalForTime() {
        ForwardDecelerate instance = new ForwardDecelerate();
        Rover rover;
        System.out.println("pressLeftPedalForTime");

        // negative: this pedal action is never allowed in ForwardDecelerate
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
