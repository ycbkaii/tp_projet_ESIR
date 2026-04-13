package tpEsir;

import java.sql.Connection;
import java.sql.SQLException;

public class App {

    public static void main(String[] args) {

        System.out.println("Hello World!");
        try {
            Connection conn = DatabaseConnection.getConnection();
            System.out.println(conn.getCatalog());
            conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }
}
