package designpatterns.state;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertNull;
import org.junit.Test;

/**
 * JUnit tests for {@link Context} (State pattern).
 *
 * @author Sriya Kandula
 * @version 1.0
 */
public class ContextTest {

    /**
     * Creates the test class.
     */
    public ContextTest() {
    }

    /**
     * Test of setState method, of class Context.
     */
    @Test
    public void testSetState() {
        System.out.println("setState");
        Context instance = new Context();
        State state = new StartState();

        // positive
        instance.setState(state);
        assertEquals(state, instance.getState());

        // negative: after changing to the stop state it is no longer the start state
        instance.setState(new StopState());
        assertNotEquals(state, instance.getState());
    }

    /**
     * Test of getState method, of class Context.
     */
    @Test
    public void testGetState() {
        System.out.println("getState");
        Context instance = new Context();

        // a new context has no state yet
        assertNull(instance.getState());

        // positive
        State expResult = new StopState();
        instance.setState(expResult);
        State result = instance.getState();
        assertEquals(expResult, result);
    }
}
