package rmi.server;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class HelloImpl extends UnicastRemoteObject implements Hello {

    public HelloImpl() throws RemoteException{
        super();
    }

    public String sayHello() throws RemoteException {
        return "Hello from Dominique's pc";
    }
    public static void main(String[] args) {
        try {

            HelloImpl obj = new HelloImpl();
            //Enregistrement de l'objet dans le RMI
            java.rmi.registry.LocateRegistry.createRegistry(1099);
            java.rmi.registry.Registry registry = java.rmi.registry.LocateRegistry.getRegistry();
            registry.rebind("Hello", obj);
            System.out.println("Serveur prêt !");

        } catch (Exception e) {
            System.err.println("Erreur du Serveur : " + e);
        }

    }

}
