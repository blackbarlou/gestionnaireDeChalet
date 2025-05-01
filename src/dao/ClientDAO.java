package dao;

import model.Client;
import java.sql.*;
import java.util.*;

/**
 * Classe qui va nous permettre de faire le lien entre notre application et notre base de donnee oracle
 * c'est dans cette classe que seront ecrites toutes les requetes qui indexent notre DataBase
 */
public class ClientDAO {

    /**
     * Methode qui execute une requette sql et retourne la liste de client
     * @return une liste d'objet Clients
     */
    public List<Client> getTousLesClients(){
        List<Client> listeClients = new ArrayList<>();
        String requete = "SELECT * FROM Client";

        try ( Connection connect = ConnexionDB.getConnexion();
              Statement stmt = connect.createStatement();
              ResultSet rs = stmt.executeQuery(requete)) {
            while (rs.next()) {
                Client c = new Client(
                        rs.getString("Nom"),
                        rs.getString("Prenom"),
                        rs.getInt("Numero de telephone"),
                        rs.getString("Adresse")
                );
                listeClients.add(c);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return listeClients;
    }
}
