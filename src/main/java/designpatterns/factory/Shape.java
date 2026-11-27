package designpatterns.factory;

/**
 * Common interface for every shape used by the Factory pattern example.
 * <p>
 * Programming to this interface lets clients work with any shape without
 * knowing its concrete class.
 *
 * @author Sriya Kandula
 * @version 1.0
 */
public interface Shape {

    /**
     * Draws the shape by printing a line that identifies it.
     */
    void draw();

    /**
     * Returns the text that {@link #draw()} prints for this shape.
     *
     * @return the drawing message of the concrete shape
     */
    String getDrawMessage();
}
