import java.rmi.Remote;
import java.rmi.RemoteException;

/*
 * Remote Interface
 * Defines the contract for scientific operations accessible via RMI.
 */
public interface ScientificCalculator extends Remote {
    double add(double a, double b) throws RemoteException;
    double subtract(double a, double b) throws RemoteException;
    double multiply(double a, double b) throws RemoteException;
    double divide(double a, double b) throws RemoteException;

    double sin(double a) throws RemoteException;
    double cos(double a) throws RemoteException;
    double tan(double a) throws RemoteException;

    double log(double a) throws RemoteException;
    double squareRoot(double a) throws RemoteException;
    double power(double a, double b) throws RemoteException;
}