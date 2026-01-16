package DAO;

import model.Produit;
import model.Utilisateur;

import java.util.List;

public interface IProduit {
    public void addProduit(Produit p);
    public void deleteProduit(Produit p);
    public List<Produit> getAllProduits(Utilisateur u);
    public void updateProduit(Produit p);
}
