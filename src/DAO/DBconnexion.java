package DAO;

import model.Produit;
import model.Utilisateur;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DBconnexion implements IUtilisateur,IProduit {
    public String url="JDBC:mysql://localhost:3306/jdbcintro";
    public String user="root";
    public String password="";

    public DBconnexion() {
    }



    public void addUers(Utilisateur et) {
        try (
                Connection connection = DriverManager.getConnection(url, user, password);
                PreparedStatement statement = connection.prepareStatement("insert into utilisateurs (role,email,password,username) values (?,?,?,?)")
        ) {
            statement.setString(1, et.getRole());
            statement.setString(2, et.getEmail());
            statement.setString(3, et.getPassword());
            statement.setString(4, et.getUsername());
            statement.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Erreur: " + e.getMessage());
        }
    }
    public List<Utilisateur> getAllUsers(){
        List<Utilisateur> liste = new ArrayList<>();
        try(Connection connection=DriverManager.getConnection(url,user,password);
        PreparedStatement statement=connection.prepareStatement("select * from utilisateurs");
            ResultSet resultat=statement.executeQuery();){
            while (resultat.next()){
                Utilisateur u=new Utilisateur();
                u.setId(resultat.getInt("id"));
                u.setUsername(resultat.getString("username"));
                u.setEmail(resultat.getString("email"));
                u.setRole(resultat.getString("role"));
                u.setPassword(resultat.getString("password"));
                liste.add(u);
            }

        }catch (SQLException e){
            System.out.println("Erreur: " + e.getMessage());
        }
        return liste;
    }
    public void deleteUser(Utilisateur u){
        try(Connection connection=DriverManager.getConnection(url,user,password);
        PreparedStatement statement= connection.prepareStatement("delete from utilisateurs where id=?")){
            statement.setInt(1,u.getId());
            statement.executeUpdate();
        }catch (SQLException e){
            System.out.println("Erreur: " + e.getMessage());
        }
    }
    public Utilisateur connexion(String username,String motDePasse){
        try(Connection connection=DriverManager.getConnection(url,user,password);
            PreparedStatement statement=connection.prepareStatement("select * from utilisateurs where username=? and password=?");
            ){
            statement.setString(1,username);
            statement.setString(2,motDePasse);
            try (ResultSet resultat = statement.executeQuery()) {
                if (resultat.next()) {
                    Utilisateur u = new Utilisateur();
                    u.setId(resultat.getInt("id"));
                    u.setUsername(resultat.getString("username"));
                    u.setEmail(resultat.getString("email"));
                    u.setRole(resultat.getString("role"));
                    u.setPassword(resultat.getString("password"));
                    return u;
                }
            }
        }catch(SQLException e){
            System.out.println("Erreur :"+e.getMessage());
        }
        return null;
    }

    /// //Partie Produits
    public void addProduit(Produit p) {
        try (
                Connection connection = DriverManager.getConnection(url, user, password);
                PreparedStatement statement = connection.prepareStatement("insert into produits (prix,quantite,user_id,libelle) values (?,?,?,?)")
        ) {
            statement.setInt(1, p.getPrix());
            statement.setInt(2, p.getQuantite());
            statement.setInt(3, p.getUser().getId());
            statement.setString(4, p.getLibelle());
            statement.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Erreur: " + e.getMessage());
        }
    }
    public void deleteProduit(Produit p){
        try(Connection connection=DriverManager.getConnection(url,user,password);
            PreparedStatement statement= connection.prepareStatement("delete from produits where id=?")){
            statement.setInt(1, p.getId());
            statement.executeUpdate();
        }catch (SQLException e){
            System.out.println("Erreur: " + e.getMessage());
        }
    }
    public List<Produit> getAllProduits(Utilisateur u){
        List<Produit> liste = new ArrayList<>();
        try(Connection connection=DriverManager.getConnection(url,user,password);
            PreparedStatement statement=connection.prepareStatement("select * from produits where user_id=?");
            ){
            statement.setInt(1,u.getId());
            try(ResultSet resultat=statement.executeQuery();) {
                while (resultat.next()) {
                    Produit p = new Produit();
                    p.setId(resultat.getInt("id"));
                    p.setPrix(resultat.getInt("prix"));
                    p.setQuantite(resultat.getInt("quantite"));
                    p.setUser(u);
                    p.setLibelle(resultat.getString("libelle"));
                    liste.add(p);
                }
            }

        }catch (SQLException e){
            System.out.println("Erreur: " + e.getMessage());
        }
        return liste;
    }
    public void updateProduit(Produit p){
        try(Connection connection=DriverManager.getConnection(url,user,password);
        PreparedStatement statement=connection.prepareStatement("update produits SET libelle = ?, prix = ?, quantite = ? WHERE id = ?")){
            statement.setString(1, p.getLibelle());
            statement.setDouble(2, p.getPrix());
            statement.setInt(3, p.getQuantite());
            statement.setInt(4, p.getId());
            statement.executeUpdate();
        }catch (SQLException e){
            System.out.println("Erreur: " + e.getMessage());
        }
    }

}
