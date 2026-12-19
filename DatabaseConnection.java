
package fashionflairboutique;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String URL =
            "jdbc:sqlserver://DESKTOP-SQTPPI8;"
            + "databaseName=FashionFlairDB;"
            + "encrypt=true;"
            + "trustServerCertificate=true;"
            + "integratedSecurity=true;";

    public static Connection getConnection() {

        try {
            return DriverManager.getConnection(URL);

        } catch (SQLException e) {
            System.out.println("Database Connection Failed!");
            return null;
        }
    }
}