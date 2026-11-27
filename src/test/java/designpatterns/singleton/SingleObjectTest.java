package designpatterns.singleton;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import org.junit.Test;

/**
 * JUnit tests for {@link SingleObject} (Singleton pattern).
 *
 * @author Sriya Kandula
 * @version 1.0
 */
public class SingleObjectTest {

    /**
     * Creates the test class.
     */
    public SingleObjectTest() {
    }

    /**
     * Test of getInstance method, of class SingleObject.
     * Checks that only a single object can ever be created.
     */
    @Test
    public void testGetInstance() throws Exception {
        System.out.println("getInstance");

        // expResult - expected result
        SingleObject expResult = SingleObject.getInstance();
        SingleObject result = SingleObject.getInstance();
        assertEquals(expResult, result);
        // both calls return the very same object, not just an equal one
        assertSame(expResult, result);

        // the constructor is private, so "new SingleObject()" is impossible from outside
        Constructor<SingleObject> constructor = SingleObject.class.getDeclaredConstructor();
        assertTrue(Modifier.isPrivate(constructor.getModifiers()));
    }

    /**
     * Test of showMessage method, of class SingleObject.
     */
    @Test
    public void testShowMessage() {
        System.out.println("showMessage");
        SingleObject so = SingleObject.getInstance();

        String expResult, result;

        // positive test case
        expResult = "Hello Singleton Class!";
        result = so.showMessage();
        assertEquals(expResult, result);

        // negative test cases
        expResult = "Hello world";
        result = so.showMessage();
        assertNotEquals(expResult, result);
    }
}
