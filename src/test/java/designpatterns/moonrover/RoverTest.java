package designpatterns.moonrover;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

/**
 * JUnit tests for {@link Rover}, the context of the Moon Rover State pattern.
 *
 * @author Sriya Kandula
 * @version 1.0
 */
public class RoverTest {

    /**
     * Creates the test class.
     */
    public RoverTest() {
    }

    /**
     * Test of getState method, of class Rover.
     */
    @Test
    public void testGetState() {
        System.out.println("getState");
        Rover instance = new Rover();

        // a new rover starts at rest
        assertTrue(instance.getState() instanceof AtRest);
        // negative
        assertFalse(instance.getState() instanceof ForwardAccelerate);
    }

    /**
     * Test of setState method, of class Rover.
     */
    @Test
    public void testSetState() {
        System.out.println("setState");
        Rover instance = new Rover();
        RoverState state = new BackwardConstantSpeed();

        instance.setState(state);
        assertSame(state, instance.getState());
    }

    /**
     * Test of pressRightPedal method, of class Rover.
     * The rover delegates the action to its current state.
     */
    @Test
    public void testPressRightPedal() {
        System.out.println("pressRightPedal");
        Rover instance = new Rover();

        // positive: At Rest -> Move Forward (Accelerate)
        assertTrue(instance.pressRightPedal(1));
        assertTrue(instance.getState() instanceof ForwardAccelerate);

        // negative: pressing 3 times while accelerating is rejected
        assertFalse(instance.pressRightPedal(3));
        assertTrue(instance.getState() instanceof ForwardAccelerate);
    }

    /**
     * Test of pressRightPedalForTime method, of class Rover.
     */
    @Test
    public void testPressRightPedalForTime() {
        System.out.println("pressRightPedalForTime");
        Rover instance = new Rover();

        // negative: not allowed at rest
        assertFalse(instance.pressRightPedalForTime(5));
        assertTrue(instance.getState() instanceof AtRest);

        // positive: Accelerate -> Constant Speed
        instance.pressRightPedal(1);
        assertTrue(instance.pressRightPedalForTime(5));
        assertTrue(instance.getState() instanceof ForwardConstantSpeed);
    }

    /**
     * Test of pressLeftPedal method, of class Rover.
     */
    @Test
    public void testPressLeftPedal() {
        System.out.println("pressLeftPedal");
        Rover instance = new Rover();

        // negative: the left pedal cannot be pressed at rest
        assertFalse(instance.pressLeftPedal(1));
        assertTrue(instance.getState() instanceof AtRest);

        // positive: Backward Accelerate -> Decelerate -> At Rest
        instance.pressLeftPedalForTime(5);
        assertTrue(instance.pressLeftPedal(2));
        assertTrue(instance.getState() instanceof BackwardDecelerate);
        assertTrue(instance.pressLeftPedal(3));
        assertTrue(instance.getState() instanceof AtRest);
    }

    /**
     * Test of pressLeftPedalForTime method, of class Rover.
     */
    @Test
    public void testPressLeftPedalForTime() {
        System.out.println("pressLeftPedalForTime");
        Rover instance = new Rover();

        // negative: must hold for 5 seconds to start backward
        assertFalse(instance.pressLeftPedalForTime(2));
        assertTrue(instance.getState() instanceof AtRest);

        // positive
        assertTrue(instance.pressLeftPedalForTime(5));
        assertTrue(instance.getState() instanceof BackwardAccelerate);
    }

    /**
     * Test of getStateAndSubState method, of class Rover.
     */
    @Test
    public void testGetStateAndSubState() {
        System.out.println("getStateAndSubState");
        Rover instance = new Rover();

        String expResult = "Current State: At Rest, SubState: None";
        assertEquals(expResult, instance.getStateAndSubState());

        instance.pressRightPedal(1);
        expResult = "Current State: Move Forward, SubState: Accelerate";
        assertEquals(expResult, instance.getStateAndSubState());

        // negative
        assertNotEquals("Current State: At Rest, SubState: None", instance.getStateAndSubState());
    }
}
