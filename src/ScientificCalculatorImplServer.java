import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

/*
 * RMI Server Class
 * Implements the ScientificCalculator remote interface
 * Java 17+ compatible (NO SecurityManager)
 */
public class ScientificCalculatorImplServer extends UnicastRemoteObject
        implements ScientificCalculator {

    // Constructor
    protected ScientificCalculatorImplServer() throws RemoteException {
        super();
    }

    // Basic operations
    public double add(double a, double b) {
        return a + b;
    }

    public double subtract(double a, double b) {
        return a - b;
    }

    public double multiply(double a, double b) {
        return a * b;
    }

    public double divide(double a, double b) {
        return a / b;
    }

    // Scientific operations
    public double sin(double a) {
        return Math.sin(Math.toRadians(a));
    }

    public double cos(double a) {
        return Math.cos(Math.toRadians(a));
    }

    public double tan(double a) {
        return Math.tan(Math.toRadians(a));
    }

    public double log(double a) {
        return Math.log10(a);
    }

    public double squareRoot(double a) {
        return Math.sqrt(a);
    }

    public double power(double a, double b) {
        return Math.pow(a, b);
    }

    // Main method – starts the RMI server
    public static void main(String[] args) {
        try {
            ScientificCalculatorImpl server =
                    new ScientificCalculatorImpl();

            Naming.rebind("rmi://localhost/SCIENTIFIC_CALC", server);

            System.out.println("✅ Scientific Calculator RMI Server Started");
            System.out.println("🔗 Waiting for client requests...");
        } catch (Exception e) {
            System.out.println("❌ Server error:");
            e.printStackTrace();
        }
    }
}
