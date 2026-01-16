package model;

public class Produit {
    private int id;
    private int prix;
    private int quantite;
    private Utilisateur user;
    private String libelle;

    public Produit() {
    }

    public Produit(String libelle, int prix, int quantite,Utilisateur user) {
        this.id=id;
        this.libelle = libelle;
        this.prix = prix;
        this.quantite = quantite;

        this.user=user;
    }

    public Utilisateur getUser() {
        return user;
    }

    public void setUser(Utilisateur user) {
        this.user = user;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public int getPrix() {
        return prix;
    }

    public void setPrix(int prix) {
        this.prix = prix;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }


    @Override
    public String toString() {
        return "Produit{" + "id=" + id + ", prix=" + prix + ", quantite=" + quantite + ", user=" +user.getUsername()  + ", libelle='" + libelle + '\'' +
                '}';
    }
}
