package designpatterns.facade;

/**
 * Common interface for every shape in the <b>Façade</b> pattern example.
 * <p>
 * Programming to this interface lets the façade work with any shape without
 * depending on its concrete class.
 *
 * @author Sriya Kandula
 * @version 1.0
 */
public interface Shape {

    /**
     * Draws the shape.
     *
     * @return a message that identifies the shape that was drawn,
     *         for example {@code "Circle::draw()"}
     */
    String draw();
}
