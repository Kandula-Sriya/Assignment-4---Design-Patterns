package designpatterns.facade;

/**
 * The façade of the <b>Façade</b> design pattern (structural).
 * <p>
 * It hides the shape subsystem ({@link Circle}, {@link Rectangle},
 * {@link Square}) behind one simple class: the client calls
 * {@link #drawCircle()} instead of creating and using the shape objects itself.
 *
 * @author Sriya Kandula
 * @version 1.0
 */
public class ShapeMakerFacade {

    /**
     * The circle of the subsystem.
     * Rationale: created once by the façade so the client never needs to know the class.
     */
    private Shape circle;

    /**
     * The rectangle of the subsystem.
     * Rationale: created once by the façade so the client never needs to know the class.
     */
    private Shape rectangle;

    /**
     * The square of the subsystem.
     * Rationale: created once by the façade so the client never needs to know the class.
     */
    private Shape square;

    /**
     * Creates the façade and the shape objects it delegates to.
     */
    public ShapeMakerFacade() {
        circle = new Circle();
        rectangle = new Rectangle();
        square = new Square();
    }

    /**
     * Draws a circle by delegating to the {@link Circle} object.
     *
     * @return the circle's draw message, {@code "Circle::draw()"}
     */
    public String drawCircle() {
        return circle.draw();
    }

    /**
     * Draws a rectangle by delegating to the {@link Rectangle} object.
     *
     * @return the rectangle's draw message, {@code "Rectangle::draw()"}
     */
    public String drawRectangle() {
        return rectangle.draw();
    }

    /**
     * Draws a square by delegating to the {@link Square} object.
     *
     * @return the square's draw message, {@code "Square::draw()"}
     */
    public String drawSquare() {
        return square.draw();
    }
}
