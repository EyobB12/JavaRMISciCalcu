import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;

/*
 * Server-side implementation of the Scientific Calculator
 */
public class ScientificCalculatorImpl extends UnicastRemoteObject implements ScientificCalculator {

    protected ScientificCalculatorImpl() throws RemoteException {
        super();
    }

    // Mathematical Logic
    public double add(double a, double b) { return a + b; }
    public double subtract(double a, double b) { return a - b; }
    public double multiply(double a, double b) { return a * b; }
    public double divide(double a, double b) { return (b != 0) ? a / b : 0; }
    public double sin(double a) { return Math.sin(Math.toRadians(a)); }
    public double cos(double a) { return Math.cos(Math.toRadians(a)); }
    public double tan(double a) { return Math.tan(Math.toRadians(a)); }
    public double log(double a) { return Math.log10(a); }
    public double squareRoot(double a) { return Math.sqrt(a); }
    public double power(double a, double b) { return Math.pow(a, b); }

    public static void main(String[] args) {
        try {
            // Create RMI registry programmatically on port 1099
            Registry registry = LocateRegistry.createRegistry(1099);

            ScientificCalculatorImpl calculator = new ScientificCalculatorImpl();
            registry.rebind("SCIENTIFIC_CALC", calculator);

            System.out.println("============================================");
            System.out.println("✔ RMI Scientific Calculator Server is Online");
            System.out.println("✔ Waiting for client requests...");
            System.out.println("============================================");
        } catch (Exception e) {
            System.err.println("Server Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}