package designpatterns.state;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;
import org.junit.Test;

/**
 * JUnit tests for {@link StopState} (State pattern).
 *
 * @author Sriya Kandula
 * @version 1.0
 */
public class StopStateTest {

    /**
     * Creates the test class.
     */
    public StopStateTest() {
    }

    /**
     * Test of doAction method, of class StopState.
     */
    @Test
    public void testDoAction() {
        System.out.println("doAction");
        Context context = new Context();
        StopState instance = new StopState();

        // positive: the context moves into the stop state
        instance.doAction(context);
        assertEquals(instance, context.getState());

        // negative: the context is not in the other state
        assertNotEquals(new StartState().toString(), context.getState().toString());
    }

    /**
     * Test of toString method, of class StopState.
     */
    @Test
    public void testToString() {
        System.out.println("toString");
        StopState instance = new StopState();

        String expResult, result;

        // positive
        expResult = "Stop State";
        result = instance.toString();
        assertEquals(expResult, result);

        // negative
        expResult = "Start State";
        result = instance.toString();
        assertNotEquals(expResult, result);
    }
}
