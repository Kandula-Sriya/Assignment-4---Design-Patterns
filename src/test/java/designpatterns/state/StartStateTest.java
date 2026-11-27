package designpatterns.state;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;
import org.junit.Test;

/**
 * JUnit tests for {@link StartState} (State pattern).
 *
 * @author Sriya Kandula
 * @version 1.0
 */
public class StartStateTest {

    /**
     * Creates the test class.
     */
    public StartStateTest() {
    }

    /**
     * Test of doAction method, of class StartState.
     */
    @Test
    public void testDoAction() {
        System.out.println("doAction");
        Context context = new Context();
        StartState instance = new StartState();

        // positive: the context moves into the start state
        instance.doAction(context);
        assertEquals(instance, context.getState());

        // negative: the context is not in the other state
        assertNotEquals(new StopState().toString(), context.getState().toString());
    }

    /**
     * Test of toString method, of class StartState.
     */
    @Test
    public void testToString() {
        System.out.println("toString");
        StartState instance = new StartState();

        String expResult, result;

        // positive
        expResult = "Start State";
        result = instance.toString();
        assertEquals(expResult, result);

        // negative
        expResult = "Stop State";
        result = instance.toString();
        assertNotEquals(expResult, result);
    }
}
