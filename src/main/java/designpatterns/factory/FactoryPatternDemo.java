package designpatterns.factory;

/**
 * Demo class: the client gets shapes from {@link ShapeFactory} by type name.
 *
 * @author Sriya Kandula
 * @version 1.0
 */
public class FactoryPatternDemo {

    /**
     * Requests a circle, a rectangle and a square from the factory and draws them.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        ShapeFactory shapeFactory = new ShapeFactory();

        // get an object of Circle and call its draw method
        Shape shape1 = shapeFactory.getShape("CIRCLE");
        shape1.draw();

        // get an object of Rectangle and call its draw method
        Shape shape2 = shapeFactory.getShape("RECTANGLE");
        shape2.draw();

        // get an object of Square and call its draw method
        Shape shape3 = shapeFactory.getShape("SQUARE");
        shape3.draw();
    }
}
