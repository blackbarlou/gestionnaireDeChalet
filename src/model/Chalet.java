package model;

import java.util.Scanner;

public class Chalet {
    private static int id=0;
    private String nom;
    private String description;
    private String adresse;

    public Chalet(String nom, String adresse) {
        id++;
        this.nom = nom;
        this.adresse = adresse;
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
