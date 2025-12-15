package rmi.client;

import rmi.server.Hello;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Client {
    public static void main(String[] args){
        try{
            // Recherche de l'objet distant dans le registre RMI
            Registry registry = LocateRegistry.getRegistry("localhost",1099);
            Hello stub = (Hello) registry.lookup("Hello");
            // Appel de la méthode distante
            String message = stub.sayHello();
            System.out.println("Réponse du serveur : "+message);
        }catch (Exception e){
            System.err.println("Erreur du client : "+e);

        }
    }
}
