package designpatterns.moonrover;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

/**
 * JUnit tests for {@link AtRest} (Moon Rover, State pattern).
 *
 * @author Sriya Kandula
 * @version 1.0
 */
public class AtRestTest {

    /**
     * Creates the test class.
     */
    public AtRestTest() {
    }

    /**
     * Test of pressRightPedal method, of class AtRest.
     */
    @Test
    public void testPressRightPedal() {
        AtRest instance = new AtRest();
        Rover rover;
        System.out.println("pressRightPedal");

        // positive: valid actions move the rover to the next state
        rover = new Rover();
        rover.setState(instance);
        assertTrue(instance.pressRightPedal(rover, 1));
        assertTrue(rover.getState() instanceof ForwardAccelerate);

        // negative: an invalid value is rejected and the state does not change
        rover = new Rover();
        rover.setState(instance);
        assertFalse(instance.pressRightPedal(rover, 4));
        assertSame(instance, rover.getState());
    }

    /**
     * Test of pressRightPedalForTime method, of class AtRest.
     */
    @Test
    public void testPressRightPedalForTime() {
        AtRest instance = new AtRest();
        Rover rover;
        System.out.println("pressRightPedalForTime");

        // negative: this pedal action is never allowed in AtRest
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
     * Test of pressLeftPedal method, of class AtRest.
     */
    @Test
    public void testPressLeftPedal() {
        AtRest instance = new AtRest();
        Rover rover;
        System.out.println("pressLeftPedal");

        // negative: this pedal action is never allowed in AtRest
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
     * Test of pressLeftPedalForTime method, of class AtRest.
     */
    @Test
    public void testPressLeftPedalForTime() {
        AtRest instance = new AtRest();
        Rover rover;
        System.out.println("pressLeftPedalForTime");

        // positive: valid actions move the rover to the next state
        rover = new Rover();
        rover.setState(instance);
        assertTrue(instance.pressLeftPedalForTime(rover, 5));
        assertTrue(rover.getState() instanceof BackwardAccelerate);

        // negative: an invalid value is rejected and the state does not change
        rover = new Rover();
        rover.setState(instance);
        assertFalse(instance.pressLeftPedalForTime(rover, 4));
        assertSame(instance, rover.getState());
    }
}
