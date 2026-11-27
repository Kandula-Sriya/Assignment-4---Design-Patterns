package designpatterns.facade;

/**
 * Concrete Rectangle shape of the <b>Façade</b> pattern example. It is part of the
 * subsystem that {@link ShapeMakerFacade} hides from the client.
 *
 * @author Sriya Kandula
 * @version 1.0
 */
public class Rectangle implements Shape {

    /**
     * Draws a rectangle.
     *
     * @return the message {@code "Rectangle::draw()"}
     */
    @Override
    public String draw() {
        return "Rectangle::draw()";
    }
}
