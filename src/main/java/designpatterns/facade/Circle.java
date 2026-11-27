package designpatterns.facade;

/**
 * Concrete Circle shape of the <b>Façade</b> pattern example. It is part of the
 * subsystem that {@link ShapeMakerFacade} hides from the client.
 *
 * @author Sriya Kandula
 * @version 1.0
 */
public class Circle implements Shape {

    /**
     * Draws a circle.
     *
     * @return the message {@code "Circle::draw()"}
     */
    @Override
    public String draw() {
        return "Circle::draw()";
    }
}
