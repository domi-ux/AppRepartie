package rpc.seveur;

public class Etudiant {
    String idEtudiant;
    String nom;
    String prenom;

    public Etudiant(String id,String n, String p){
        idEtudiant = id;
        nom = n;
        prenom = p;
    }

    @Override
    public String toString() {
        return "Nom :"+getNom()+"Prénom :"+getPrenom();

    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getIdEtudiant() {
        return idEtudiant;
    }

    public void setIdEtudiant(String idEtudiant) {
        this.idEtudiant = idEtudiant;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }


}
