package designpatterns.factory;

/**
 * Concrete circle shape for the Factory pattern example.
 *
 * @author Sriya Kandula
 * @version 1.0
 */
public class Circle implements Shape {

    /**
     * Message printed when this circle is drawn.
     * <p>
     * Rationale: kept as a constant so the drawing text is defined in one place
     * and can be checked by the JUnit tests.
     */
    public static final String DRAW_MESSAGE = "Inside Circle::draw() method.";

    /**
     * Draws the circle by printing {@link #DRAW_MESSAGE}.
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
