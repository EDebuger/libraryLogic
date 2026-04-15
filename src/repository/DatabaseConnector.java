package repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


    public class DatabaseConnector {
        private static final String URL  = "jdbc:mysql://localhost:3306/bibliotek";
        private static final String USER = "root";
        private static final String PASS = "password";

        // Statisk metod — anropas direkt på klassen utan att skapa ett objekt
        public static Connection getConnection() throws SQLException {
            return DriverManager.getConnection(URL, USER, PASS);
        }
    }

