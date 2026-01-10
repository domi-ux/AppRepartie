package rpc.seveur;

import java.io.IOException;
import java.rmi.Remote;
import java.rmi.RemoteException;

public interface EtudiantManager {
    void AjouterEtudiant(String idEtudiant, String nom,String prenom) throws IOException;
    void afficherEtudiants() throws IOException;
    void removeEtudiant(String id) throws IOException;
    void updateEtudiant(String id, String  nom, String prenom) throws IOException;

}
