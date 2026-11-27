package designpatterns.factory;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertNull;
import org.junit.Test;

/**
 * JUnit tests for {@link ShapeFactory} (Factory pattern).
 *
 * @author Sriya Kandula
 * @version 1.0
 */
public class ShapeFactoryTest {

    /**
     * Creates the test class.
     */
    public ShapeFactoryTest() {
    }

    /**
     * Test of getShape method, of class ShapeFactory.
     */
    @Test
    public void testGetShape() {
        System.out.println("getShape");

        // input parameter
        String shapeType = "Circle";
        ShapeFactory instance = new ShapeFactory();

        Shape expResult = new Circle();
        Shape result = instance.getShape(shapeType);
        assertEquals(expResult.getClass(), result.getClass());

        // the shape type is not case sensitive
        shapeType = "SqUAre";
        expResult = new Square();
        result = instance.getShape(shapeType);
        assertEquals(expResult.getClass(), result.getClass());

        shapeType = "RECTANGLE";
        expResult = new Rectangle();
        result = instance.getShape(shapeType);
        assertEquals(expResult.getClass(), result.getClass());

        // negative: a circle request must not give a square
        shapeType = "Circle";
        expResult = new Square();
        result = instance.getShape(shapeType);
        assertNotEquals(expResult.getClass(), result.getClass());

        // negative: unknown or missing shape types give null
        assertNull(instance.getShape("Triangle"));
        assertNull(instance.getShape(null));
    }
}
