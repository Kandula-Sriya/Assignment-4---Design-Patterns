package designpatterns.singleton;

/**
 * Demo class that shows how a client obtains the singleton instance.
 *
 * @author Sriya Kandula
 * @version 1.0
 */
public class SingletonPatternDemo {

    /**
     * Gets the single SingleObject instance and shows its message.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        // Illegal construct - compile-time error: SingleObject() has private access
        // SingleObject object = new SingleObject();

        // Get the only object available
        SingleObject object = SingleObject.getInstance();
        SingleObject another = SingleObject.getInstance();

        // Show the message
        System.out.println(object.showMessage());
        System.out.println("Both references point to the same object: " + (object == another));
    }
}
