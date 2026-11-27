package designpatterns.facade;

/**
 * Demo class: the client asks the {@link ShapeMakerFacade} to draw shapes.
 *
 * @author Sriya Kandula
 * @version 1.0
 */
public class FacadePatternDemo {

    /**
     * Draws each shape through the façade and prints the results.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        ShapeMakerFacade shapeMaker = new ShapeMakerFacade();

        System.out.println(shapeMaker.drawCircle());
        System.out.println(shapeMaker.drawRectangle());
        System.out.println(shapeMaker.drawSquare());
    }
}
