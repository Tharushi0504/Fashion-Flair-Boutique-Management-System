
package fashionflairboutique;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO {

    public boolean login(String username, String password) {

        String sql = "SELECT password FROM dbo.[USER] WHERE username = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            if (con == null) {
                return false;
            }

            pst.setString(1, username);

            try (ResultSet rs = pst.executeQuery()) {

                if (rs.next()) {
                    String storedHash = rs.getString("password");

                    return PasswordUtil.verifyPassword(
                            password, storedHash);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}