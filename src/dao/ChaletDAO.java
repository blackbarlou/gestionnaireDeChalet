package dao;

import model.*;

import java.sql.*;
import java.util.*;

public class ChaletDAO {
    /**
     * Methode qui execute une requete sql et retourne la liste des chalets
     * @return une liste de tous les chalets
     */
    public List<Chalet> getTousLesChalets(){
        List<Chalet> listeChalets = new ArrayList<>();
        String requete = "SELECT * FROM Chalet";

        try (Connection conn = ConnexionDB.getConnexion();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(requete)) {

            while (rs.next()) {
                Chalet c = new Chalet(
                        rs.getString("Nom"),
                        rs.getString("Adresse"),
                        rs.getInt("prix"),
                        rs.getInt("capacite")
                );
                listeChalets.add(c);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return listeChalets;
    }
}
