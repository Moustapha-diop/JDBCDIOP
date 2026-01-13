import DAO.DBconnexion;
import DAO.MenuUtil;
import model.Produit;
import model.Utilisateur;

import java.sql.*;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static final Scanner scanner = new Scanner(System.in);
    static final DBconnexion db=new DBconnexion();
    public static void main(String[] args) throws SQLException {
            menuConnexion();
    }

    private static boolean menuAdmin() {
        System.out.println("=== TABLEAU DE BORD ADMIN ===");
        System.out.println("1. Ajouter un utilisateur");
        System.out.println("2. Lister les utilisateurs");
        System.out.println("3. Supprimer un utilisateur");
        System.out.println("4. Se deconnecter");
        System.out.println("0. QUITTER");
        System.out.println("Faites un choix");
        int choix = MenuUtil.lireEntier(scanner, 0, 4);
        switch (choix){
            case 1:
                ajoutUtiliateur();
                break;
            case 2:
                literUtilisateur();
                break;
            case 3:
                supprimerUtilisateur();
                break;
            case 4:
               menuConnexion();
            case 0:
                System.out.println("AUREVOIR");
               System.exit(0);
        }
    return  true;

    }
    private static boolean menuUser(Utilisateur utilisateur) {
        System.out.println("=== TABLEAU DE BORD USER ===");

        System.out.println("1. ajouter un produit");
        System.out.println("2. modifier un produit");
        System.out.println("3. supprimer un produit");
        System.out.println("4. lister mes produits");
        System.out.println("5. se deconnecter");
        System.out.println("0. QUITTER");
        System.out.println("Faites un choix");
        int choix = MenuUtil.lireEntier(scanner, 0, 5);
        switch (choix){
            case 1:
                ajoutProduit(utilisateur);
                break;
            case 2:
                modifierProduit(utilisateur);
                break;
            case 3:
                supprimerProduit(utilisateur);
                break;
            case 4:
                literProduit(utilisateur);
                break;
            case 5:
              menuConnexion();
            case 0:
                System.out.println("AUREVOIR");
               System.exit(0);
        }
        return  true;

    }


    public static void menuConnexion(){
        Utilisateur utilisateur=new Utilisateur();
        utilisateur=null;
        while (utilisateur==null){
            System.out.println("############ --CONNEXION-- ############");
            System.out.println();
            System.out.println("Entrer votre username");
            String username=scanner.nextLine();
            System.out.println("Entrer votre mot de passe");
            String password=scanner.nextLine();
            utilisateur=db.connexion(username,password);
            if(utilisateur==null){
                System.out.println("username ou password incorrecte");
            }else {
                if(utilisateur.getRole().equalsIgnoreCase("admin")){
                    while(true) {
                        menuAdmin();
                    }
                }else {
                    while (true){
                        menuUser(utilisateur);
                    }

                }
            }
        }

    }

    public static void ajoutUtiliateur(){
        System.out.println("========AJOUT UTILIATEUR==========");
        System.out.println("Entrer le username");
        String username=MenuUtil.lireUsername(scanner);
        System.out.println("Entrer le role");
        String role=MenuUtil.lireRole(scanner);
        System.out.println("Entrer l'email");
        String email=MenuUtil.lireEmail(scanner);
        System.out.println("Entrer le mot de passe");
        String password=MenuUtil.lirePassword(scanner);
        Utilisateur utilisateur =new Utilisateur(email,password,role,username);
        db.addUers(utilisateur);
        System.out.println("Utilisateur ajoute avec succes!!!");
    }

    public static void literUtilisateur(){
        System.out.println("======== LISTES DES UTILISATEURS ==========");
        List<Utilisateur> users = db.getAllUsers();
        if (users.isEmpty()) {
            System.out.println("Aucun utilisateur trouve.");

        }else {
            users.forEach(utilisateur -> System.out.println(utilisateur));
        }
    }

    public static void supprimerUtilisateur() {
        System.out.println("======== SUPPRESSION D'UN UTILISATEUR ==========");
        List<Utilisateur> users = db.getAllUsers();
        if (users.isEmpty()) {
            System.out.println("La liste est vide.");
            return;
        }
        users.forEach(System.out::println);
        System.out.print("\nEntrez l'ID de l'utilisateur à supprimer : ");
        int id = MenuUtil.lireEntier(scanner, 1, Integer.MAX_VALUE);
        Utilisateur uASupprimer = new Utilisateur();
        uASupprimer.setId(id);
        System.out.print("Confirmez-vous la suppression de l'utilateur numero " + id + " ? (O/N) : ");
        String confirm = scanner.nextLine();
        if (confirm.equalsIgnoreCase("O")) {
            db.deleteUser(uASupprimer);
            System.out.println("Utiliateur supprimer avec succes !!!");
        } else {
            System.out.println("Action annulée.");
        }
    }

    public static void ajoutProduit(Utilisateur u){
        System.out.println("========AJOUT PRODUIT==========");
        System.out.println("Entrer le prix");
        int prix=MenuUtil.lireEntier(scanner,1,Integer.MAX_VALUE);
        System.out.println("Entrer la quantite");
        int quantite=MenuUtil.lireEntier(scanner,0,Integer.MAX_VALUE);
        System.out.println("Entrer le libelle");
        String libelle=scanner.nextLine();
       Produit p =new Produit(libelle,prix,quantite,u.getId());
        db.addProduit(p);
        System.out.println("Produit ajoute avec succes!!!");
    }

    public static void supprimerProduit(Utilisateur u) {
        System.out.println("======== SUPPRESSION D'UN PRODUIT ==========");
        List<Produit> produits = db.getAllProduits(u);
        if (produits.isEmpty()) {
            System.out.println("La liste est vide.");
            return;
        }
        produits.forEach(System.out::println);
        System.out.print("\nEntrez l'ID du produit à supprimer : ");
        int id = MenuUtil.lireEntier(scanner, 1, Integer.MAX_VALUE);
        Produit pASupprimer = new Produit();
        pASupprimer.setId(id);
        System.out.print("Confirmez-vous la suppression du produit numero " + id + " ? (O/N) : ");
        String confirm = scanner.nextLine();
        if (confirm.equalsIgnoreCase("O")) {
            db.deleteProduit(pASupprimer);
            System.out.println("Produit supprimé avec succes !!!");
        } else {
            System.out.println("Action annulée.");
        }
    }
    public static void literProduit(Utilisateur utilisateur){
        System.out.println("======== LISTES DES PRODUITS ==========");
        List<Produit> produits = db.getAllProduits(utilisateur);
        if (produits.isEmpty()) {
            System.out.println("Aucun utilisateur trouve.");

        }else {
            produits.forEach(prod -> System.out.println(prod));
        }
    }

    public static void modifierProduit(Utilisateur u) {
        System.out.println("======== MODIFIER UN PRODUIT ==========");

        System.out.print("Entrez l'ID du produit à modifier : ");
        int id = MenuUtil.lireEntier(scanner, 1, Integer.MAX_VALUE);
        System.out.print("Nouveau libelle : ");
        String nouveauLibelle =scanner.nextLine();
        System.out.print("Nouveau prix : ");
        int nouveauPrix = MenuUtil.lireEntier(scanner,1,Integer.MAX_VALUE);
        System.out.print("Nouvelle quantite : ");
        int nouvelleQuantite = MenuUtil.lireEntier(scanner,1,Integer.MAX_VALUE);
        Produit p = new Produit(nouveauLibelle,nouveauPrix,nouvelleQuantite,u.getId());
        p.setId(id);
        db.updateProduit(p);
       
    }
}

