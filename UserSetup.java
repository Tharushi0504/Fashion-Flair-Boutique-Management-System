
package fashionflairboutique;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class UserSetup {

    public static void main(String[] args) {

        addUser("assistant1", "Assistant@123",
                "Demo Assistant", "SalesAssistant", "0770000001");

        addUser("manager1", "Manager@123",
                "Demo Manager", "BoutiqueManager", "0770000002");
    }

    private static void addUser(String username, String password,
            String fullName, String role, String contactNo) {

        String sql = "UPDATE dbo.[USER] "
                + "SET password = ?, fullName = ?, role = ?, contactNo = ? "
                + "WHERE username = ?";

        try (Connection con = DatabaseConnection.getConnection()) {

            if (con == null) {
                System.out.println("Database connection failed!");
                return;
            }

            try (PreparedStatement pst = con.prepareStatement(sql)) {

                pst.setString(1, PasswordUtil.hashPassword(password));
                pst.setString(2, fullName);
                pst.setString(3, role);
                pst.setString(4, contactNo);
                pst.setString(5, username);

                int rows = pst.executeUpdate();

                if (rows > 0) {
                    System.out.println(username + " updated successfully!");
                } else {
                    System.out.println(username + " not found!");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}