package designpatterns.moonrover;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

/**
 * JUnit tests for {@link BackwardDecelerate} (Moon Rover, State pattern).
 *
 * @author Sriya Kandula
 * @version 1.0
 */
public class BackwardDecelerateTest {

    /**
     * Creates the test class.
     */
    public BackwardDecelerateTest() {
    }

    /**
     * Test of pressRightPedal method, of class BackwardDecelerate.
     */
    @Test
    public void testPressRightPedal() {
        BackwardDecelerate instance = new BackwardDecelerate();
        Rover rover;
        System.out.println("pressRightPedal");

        // negative: this pedal action is never allowed in BackwardDecelerate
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
     * Test of pressRightPedalForTime method, of class BackwardDecelerate.
     */
    @Test
    public void testPressRightPedalForTime() {
        BackwardDecelerate instance = new BackwardDecelerate();
        Rover rover;
        System.out.println("pressRightPedalForTime");

        // negative: this pedal action is never allowed in BackwardDecelerate
        rover = new Rover();
        rover.setState(instance);
        assertFalse(instance.pressRightPedalForTime(rover, 1));
        assertSame(instance, rover.getState());

        // negative: an invalid value is rejected and the state does not change
        rover = new Rover();
        rover.setState(instance);
        assertFalse(instance.pressRightPedalForTime(rover, 4));
        assertSame(instance, rover.getState());
    }

    /**
     * Test of pressLeftPedal method, of class BackwardDecelerate.
     */
    @Test
    public void testPressLeftPedal() {
        BackwardDecelerate instance = new BackwardDecelerate();
        Rover rover;
        System.out.println("pressLeftPedal");

        // positive: valid actions move the rover to the next state
        rover = new Rover();
        rover.setState(instance);
        assertTrue(instance.pressLeftPedal(rover, 1));
        assertTrue(rover.getState() instanceof BackwardConstantSpeed);
        rover = new Rover();
        rover.setState(instance);
        assertTrue(instance.pressLeftPedal(rover, 2));
        assertTrue(rover.getState() instanceof BackwardAccelerate);
        rover = new Rover();
        rover.setState(instance);
        assertTrue(instance.pressLeftPedal(rover, 3));
        assertTrue(rover.getState() instanceof AtRest);

        // negative: an invalid value is rejected and the state does not change
        rover = new Rover();
        rover.setState(instance);
        assertFalse(instance.pressLeftPedal(rover, 4));
        assertSame(instance, rover.getState());
    }

    /**
     * Test of pressLeftPedalForTime method, of class BackwardDecelerate.
     */
    @Test
    public void testPressLeftPedalForTime() {
        BackwardDecelerate instance = new BackwardDecelerate();
        Rover rover;
        System.out.println("pressLeftPedalForTime");

        // negative: this pedal action is never allowed in BackwardDecelerate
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
