package designpatterns.facade;

/**
 * Concrete Square shape of the <b>Façade</b> pattern example. It is part of the
 * subsystem that {@link ShapeMakerFacade} hides from the client.
 *
 * @author Sriya Kandula
 * @version 1.0
 */
public class Square implements Shape {

    /**
     * Draws a square.
     *
     * @return the message {@code "Square::draw()"}
     */
    @Override
    public String draw() {
        return "Square::draw()";
    }
}
