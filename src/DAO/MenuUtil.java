package DAO;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class MenuUtil {
    public static void clearScreen(){
        try {
            final String os = System.getProperty("os.name");
            if(os.contains("Windows")){
                new ProcessBuilder("cmd", "cls", "/c").inheritIO().start().waitFor();
            }else{
                System.out.flush();
            }
        } catch (Exception e) {
            for(int i=0; i<50;i++){
                System.out.println();
            }

        }
    }
    public static int lireEntier(Scanner scanner, int min , int max){
        int valeur=0;
        boolean valide = false;

        while(!valide){
            try{
                String input = scanner.nextLine();
                valeur = Integer.parseInt(input);
                if(valeur>= min && valeur<=max){
                    valide=true;
                }else{
                    System.out.println("Veuiller saisir un nombre entre "+min+" et "+max + ":");
                }
            } catch (Exception e) {
                System.out.println("Veuiller saisir un nombre entier valide: ");
            }
        }
        return  valeur;
    }

    public static BigDecimal lireBigDecimal(Scanner scanner){
        BigDecimal valeur=null;
        boolean valide = false;

        while(!valide){
            try{
                String input = scanner.nextLine();
                valeur =new BigDecimal(input);
                valide=true;
            } catch (Exception e) {
                System.out.println("Veuiller saisir un nombre reel valide: ");
            }
        }
        return  valeur;
    }

    public static LocalDate saisiDate(Scanner scanner){
        boolean verif=false;
        LocalDate date=null;
        String dateChaine="";
        while(dateChaine.length()!=10){
            System.out.println("Entrer la date complet sous format 'dd/MM/yyyy'");
            dateChaine=scanner.nextLine();
        }

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        try {
            date = LocalDate.parse(dateChaine, formatter);
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        return date;
    }

    public static void waitinput(Scanner scanner){
        System.out.println("\nAppuyer sur entrer pour continuer...");
        scanner.nextLine();
    }

    public static String lireUsername(Scanner scanner) {
        String input;
        while (true) {
            System.out.print("Username (min 4 caractères) : ");
            input = scanner.nextLine().trim();
            if (input.length() >= 4) {
                return input;
            }
            System.out.println("Erreur : Le nom d'utilisateur est trop court.");
        }
    }

    public static String lireEmail(Scanner scanner) {
        String input;
        while (true) {
            System.out.print("Email : ");
            input = scanner.nextLine().trim();
            if (input.contains("@") && input.length() > 3) {
                return input;
            }
            System.out.println("Erreur : Format d'email invalide (doit contenir '@').");
        }
    }

    public static String lirePassword(Scanner scanner) {
        String input;
        while (true) {
            System.out.print("Mot de passe (min 6 caractères) : ");
            input = scanner.nextLine().trim();
            if (input.length() >= 6) {
                return input;
            }
            System.out.println("Erreur : Le mot de passe est trop court.");
        }
    }

    public static String lireRole(Scanner scanner) {
        String input;
        while (true) {
            System.out.print("Rôle (ADMIN/USER) : ");
            input = scanner.nextLine().trim().toUpperCase();
            if (input.equals("ADMIN") || input.equals("USER")) {
                return input;
            }
            System.out.println("Erreur : Le rôle doit être 'ADMIN' ou 'USER'.");
        }
    }

}
