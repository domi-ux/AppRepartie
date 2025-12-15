package rmi.server;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface UserManager extends Remote {

    boolean addUser(String username, String email) throws RemoteException;

    boolean removeUser(String username) throws RemoteException;

    boolean updateUserEmail(String username, String newEmail) throws RemoteException;
}
