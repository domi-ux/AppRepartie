package rmi.client;

import rmi.server.UserManager;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

public class ClientExo {

    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            UserManager stub = (UserManager) registry.lookup("UserManager");

            Scanner sc = new Scanner(System.in);
            int choix;

            do {
                System.out.println("\n--- MENU ---");
                System.out.println("1. Créer un compte");
                System.out.println("2. Modifier email");
                System.out.println("3. Supprimer compte");
                System.out.println("0. Quitter");
                System.out.print("Choix : ");
                choix = sc.nextInt();
                sc.nextLine();

                switch (choix) {
                    case 1:
                        System.out.print("Username : ");
                        String u = sc.nextLine();
                        System.out.print("Email : ");
                        String e = sc.nextLine();
                        System.out.println(
                                stub.addUser(u, e)
                                        ? "Compte créé"
                                        : "Utilisateur existe déjà"
                        );
                        break;

                    case 2:
                        System.out.print("Username : ");
                        u = sc.nextLine();
                        System.out.print("Nouvel email : ");
                        e = sc.nextLine();
                        System.out.println(
                                stub.updateUserEmail(u, e)
                                        ? "Email modifié"
                                        : "Utilisateur introuvable"
                        );
                        break;

                    case 3:
                        System.out.print("Username : ");
                        u = sc.nextLine();
                        System.out.println(
                                stub.removeUser(u)
                                        ? "Compte supprimé"
                                        : "Utilisateur introuvable"
                        );
                        break;
                }

            } while (choix != 0);

        } catch (Exception e) {
            System.err.println("Erreur client : " + e);
        }
    }
}
