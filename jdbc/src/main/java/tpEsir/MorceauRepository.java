package tpEsir;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MorceauRepository {

    // Recherche les morceaux d’un artiste par son nom.
    // Retourne une liste de chaines "titre - album (duree)"
    public List<String> findByArtiste (String nomArtiste) throws
            SQLException {
        String sql = "";
        List<String> resultats = new ArrayList<>();
        // try-with-resources : Connection et PreparedStatement sont fermes
        // automatiquement , meme en cas d’exception
        try (Connection conn = DatabaseConnection.getConnection(); ) {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, nomArtiste);
            // executeQuery() pour un SELECT ; executeUpdate() pour INSERT /UPDATE/ DELETE
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    String ligne = rs.getString("")
                            + ". " + rs.getString("")
                            + " (" + rs.getInt("") + "s"
                            + ", " + rs.getInt("") + " écoutes)";
                    resultats.add(ligne);
                }
            }
        }
        // executeQuery() pour un SELECT ; executeUpdate() pour INSERT /UPDATE/ DELETE

        return resultats;
    }

    // Insertions
    public int enregistrerEcoute(int idUser, int idMorceaux) throws SQLException {
        String sql = "";
        int result;
        try (Connection conn = DatabaseConnection.getConnection();) {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, idUser);
            stmt.setInt(2, idMorceaux);
            result = stmt.executeUpdate();
        }
        return result;
    }

    public int renamePlaylist(int idPlaylist, String newName) throws SQLException {
        String sql = "";
        int result;
        try (Connection conn = DatabaseConnection.getConnection();) {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, newName);
            stmt.setInt(1, idPlaylist);
            result = stmt.executeUpdate();
        }
        return result;
    }

    public int deleteSongFromPlaylist(int idPlaylist, int songId) throws SQLException {
        String sql = "";
        int result;
        try (Connection conn = DatabaseConnection.getConnection();) {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, idPlaylist);
            stmt.setInt(2, songId);
            result = stmt.executeUpdate();
        }
        return result;
    }
}
