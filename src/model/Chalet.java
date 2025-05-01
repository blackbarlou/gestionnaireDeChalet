package model;

import java.util.Scanner;

public class Chalet {
    private static int id=0;
    private String nom;
    private String description;
    private String adresse;
    private int prix;
    private int capacite;

    public Chalet(String nom, String adresse, int prix, int capacite) {
        id++;
        this.nom = nom;
        this.adresse = adresse;
        this.prix = prix;
        this.capacite = capacite;
    }

    //getters and setters
    public String getNom() {
        return nom;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription() {
        System.out.println("Veillez entrer le nom du chalet");
        Scanner sc = new Scanner(System.in);
        this.description = sc.nextLine();
    }

    public int getPrix() {
        return prix;
    }

    public void setPrix(int prix) {
        this.prix = prix;
    }

    public int getCapacite() {
        return capacite;
    }

    public String getAdresse() {
        return adresse;
    }

    @Override
    public String toString() {
        return "Chalet{" +
                "id =" + id +
                ", nom ='" + nom + '\'' +
                ", description du Chalet ='" + description + '\'' +
                ", adresse du chalet ='" + adresse + '\'' +
                '}';
    }
}
