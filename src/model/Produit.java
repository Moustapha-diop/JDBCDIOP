package model;

public class Produit {
    private int id;
    private int prix;
    private int quantite;
    private int user_id;
    private String libelle;

    public Produit() {
    }

    public Produit(String libelle, int prix, int quantite, int user_id) {
        this.id=id;
        this.libelle = libelle;
        this.prix = prix;
        this.quantite = quantite;
        this.user_id = user_id;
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

    public int getUser_id() {
        return user_id;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }

    @Override
    public String toString() {
        return "Produit{" + "id=" + id + ", prix=" + prix + ", quantite=" + quantite + ", user_id=" + user_id + ", libelle='" + libelle + '\'' +
                '}';
    }
}
