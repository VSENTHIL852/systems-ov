package dao;

import util.DBConnection;
import java.sql.*;

public class CandidateDAO {

    public void displayCandidates() {
        String sql = "SELECT candidate_id, name, party FROM candidates";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\nID\tCandidate\tParty");
            System.out.println("-----------------------------------");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("candidate_id") + "\t" +
                    rs.getString("name") + "\t" +
                    rs.getString("party")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public boolean candidateExists(int id) {
        String sql = "SELECT 1 FROM candidates WHERE candidate_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeQuery().next();

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean castVote(int id) {
        String sql = "UPDATE candidates SET vote_count = vote_count + 1 WHERE candidate_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public void displayResults() {
        String sql = "SELECT name, party, vote_count FROM candidates ORDER BY vote_count DESC";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\nCandidate\tParty\tVotes");
            System.out.println("-----------------------------------");

            while (rs.next()) {
                System.out.println(
                    rs.getString("name") + "\t" +
                    rs.getString("party") + "\t" +
                    rs.getInt("vote_count")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
