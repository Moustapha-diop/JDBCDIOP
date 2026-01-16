package DAO;

import model.Utilisateur;

import java.util.List;

public interface IUtilisateur {
    public void addUers(Utilisateur et);
    public List<Utilisateur> getAllUsers();
    public void deleteUser(Utilisateur u);
    public Utilisateur connexion(String username,String motDePasse);
}
