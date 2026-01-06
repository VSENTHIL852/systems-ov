package dao;

import util.DBConnection;
import util.OTPGenerator;
import java.sql.*;
import java.util.Scanner;

public class AdminDAO {

    public boolean adminLogin(Scanner sc) {
        System.out.print("Enter Admin Username: ");
        String user = sc.nextLine().trim();

        System.out.print("Enter Password: ");
        String pass = sc.nextLine().trim();

        String sql = "SELECT email FROM admin WHERE username=? AND password=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, user);
            ps.setString(2, pass);

            ResultSet rs = ps.executeQuery();

            if (!rs.next()) {
                System.out.println("Invalid admin credentials!");
                return false;
            }

            String otp = OTPGenerator.generateOTP();
            System.out.println("OTP (Demo): " + otp);

            System.out.print("Enter OTP: ");
            String inputOtp = sc.nextLine();

            if (!otp.equals(inputOtp)) {
                System.out.println("Invalid OTP!");
                return false;
            }

            System.out.println("Admin login successful!");
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public void displayVotingStatistics() {
        String sql = "SELECT COUNT(*) total, SUM(has_voted) voted FROM voters";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            if (rs.next()) {
                System.out.println("\nTotal Voters : " + rs.getInt("total"));
                System.out.println("Votes Cast   : " + rs.getInt("voted"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
