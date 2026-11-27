package designpatterns.factory;

/**
 * Concrete rectangle shape for the Factory pattern example.
 *
 * @author Sriya Kandula
 * @version 1.0
 */
public class Rectangle implements Shape {

    /**
     * Message printed when this rectangle is drawn.
     * <p>
     * Rationale: kept as a constant so the drawing text is defined in one place
     * and can be checked by the JUnit tests.
     */
    public static final String DRAW_MESSAGE = "Inside Rectangle::draw() method.";

    /**
     * Draws the rectangle by printing {@link #DRAW_MESSAGE}.
     */
    @Override
    public void draw() {
        System.out.println(DRAW_MESSAGE);
    }

    /**
     * Returns the text printed by {@link #draw()}.
     *
     * @return {@link #DRAW_MESSAGE}
     */
    @Override
    public String getDrawMessage() {
        return DRAW_MESSAGE;
    }
}
