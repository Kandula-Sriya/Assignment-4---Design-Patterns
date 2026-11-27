package designpatterns.singleton;

/**
 * The <b>Singleton</b> design pattern (creational).
 * <p>
 * The constructor is private, so no other class can create a SingleObject.
 * The only object is created by the class itself and is reached through
 * {@link #getInstance()}.
 *
 * @author Sriya Kandula
 * @version 1.0
 */
public class SingleObject {

    /**
     * The one and only instance of this class.
     * <p>
     * Rationale: it is {@code static} so it belongs to the class rather than to
     * an object, and {@code final} so it can never be replaced by another object.
     */
    private static final SingleObject instance = new SingleObject();

    /**
     * Private constructor, so the class cannot be instantiated from outside.
     */
    private SingleObject() {
    }

    /**
     * Returns the only object of this class.
     *
     * @return the single SingleObject instance (always the same object)
     */
    public static SingleObject getInstance() {
        return instance;
    }

    /**
     * Returns the singleton's message.
     *
     * @return the text {@code "Hello Singleton Class!"}
     */
    public String showMessage() {
        return "Hello Singleton Class!";
    }
}
