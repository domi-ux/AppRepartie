package rpc.seveur;

import java.io.*;
import java.net.*;
import java.util.HashMap;
import java.util.Map;

public class EtudiantManagerImpl implements EtudiantManager{

    Map<String, Etudiant> etudiants;

    public EtudiantManagerImpl(){
        etudiants = new HashMap<>();
    }


    @Override
    public void AjouterEtudiant(String idEtudiant, String nom,String prenom) throws IOException {
        Etudiant etudiant = new Etudiant(idEtudiant, nom,prenom);
        etudiants.put(idEtudiant,etudiant);
    }

    @Override
    public void afficherEtudiants() throws IOException {
        for(Map.Entry<String,Etudiant> item : etudiants.entrySet()){
            System.out.println("Etudiant: "+item.getValue());
        }


    }

    @Override
    public void removeEtudiant(String id) throws IOException {
        etudiants.remove(id);
    }

    @Override
    public void updateEtudiant(String id, String nom, String prenom) throws IOException {
        if (etudiants.containsKey(id)){
            Etudiant etudiant = new Etudiant(id,nom,prenom);
            etudiants.put(id,etudiant);
        }
    }



    public static void main (String[] args) throws IOException{

        ServerSocket server = new ServerSocket(1234);
        System.out.println("RPC Server en cours d'exécution...");

        while (true) {
            Socket client = server.accept();
            BufferedReader in = new BufferedReader( new InputStreamReader(client.getInputStream()));
            PrintWriter out = new PrintWriter(client.getOutputStream(), true);

            EtudiantManager etudiantManager = new EtudiantManagerImpl();


        }
    }

}
