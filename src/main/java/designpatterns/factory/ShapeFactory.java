package designpatterns.factory;

/**
 * ShapeFactory is the <b>Factory</b> (creational pattern).
 * <p>
 * Clients ask the factory for a shape by name ("CIRCLE", "RECTANGLE",
 * "SQUARE") and receive it through the common {@link Shape} interface. The
 * creation logic, meaning which concrete class to instantiate, stays inside
 * the factory.
 *
 * @author Sriya Kandula
 * @version 1.0
 */
public class ShapeFactory {

    /**
     * Creates a shape object of the requested type.
     *
     * @param shapeType the kind of shape wanted: "CIRCLE", "RECTANGLE" or
     *                  "SQUARE" (case-insensitive)
     * @return a new {@link Circle}, {@link Rectangle} or {@link Square};
     *         {@code null} if {@code shapeType} is null or not a known shape
     */
    public Shape getShape(String shapeType) {
        if (shapeType == null) {
            return null;
        }
        if (shapeType.equalsIgnoreCase("CIRCLE")) {
            return new Circle();
        } else if (shapeType.equalsIgnoreCase("RECTANGLE")) {
            return new Rectangle();
        } else if (shapeType.equalsIgnoreCase("SQUARE")) {
            return new Square();
        }
        return null;
    }
}
