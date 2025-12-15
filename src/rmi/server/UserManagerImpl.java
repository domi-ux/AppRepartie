package rmi.server;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;
import java.util.HashMap;
import java.util.Map;

public class UserManagerImpl extends UnicastRemoteObject implements UserManager {

    private Map<String, String> users;

    public UserManagerImpl() throws RemoteException {
        users = new HashMap<>();
    }

    @Override
    public boolean addUser(String username, String email) throws RemoteException {
        if (users.containsKey(username)) {
            return false;
        }
        users.put(username, email);
        System.out.println("Utilisateur ajouté : " + username);
        return true;
    }

    @Override
    public boolean removeUser(String username) throws RemoteException {
        if (!users.containsKey(username)) {
            return false;
        }
        users.remove(username);
        System.out.println("Utilisateur supprimé : " + username);
        return true;
    }

    @Override
    public boolean updateUserEmail(String username, String newEmail) throws RemoteException {
        if (!users.containsKey(username)) {
            return false;
        }
        users.put(username, newEmail);
        System.out.println("Email modifié pour : " + username);
        return true;
    }

    public static void main(String[] args) {
        try {
            // Créer l'objet distant
            UserManager userManager = new UserManagerImpl();

            // Lancer le registre RMI
            Registry registry = LocateRegistry.createRegistry(1099);

            // Enregistrer l'objet distant
            registry.rebind("UserManager", userManager);

            System.out.println("Serveur RMI prêt...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
