package dao;

import model.Voter;
import util.DBConnection;
import java.sql.*;

public class VoterDAO {

    public Voter validateLogin(String voterId, String password) {
        String query = "SELECT * FROM voters WHERE voter_id = ? AND password = ?";

        try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement pstmt = connection.prepareStatement(query)
        ) {
            pstmt.setString(1, voterId.trim());
            pstmt.setString(2, password.trim());

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                Voter voter = new Voter();
                voter.setVoterId(rs.getString("voter_id"));
                voter.setName(rs.getString("name"));
                voter.setPassword(rs.getString("password"));
                voter.setEmail(rs.getString("email"));
                voter.setHasVoted(rs.getBoolean("has_voted"));
                return voter;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean hasVoted(String voterId) {
        String query = "SELECT has_voted FROM voters WHERE voter_id = ?";

        try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement pstmt = connection.prepareStatement(query)
        ) {
            pstmt.setString(1, voterId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getBoolean("has_voted");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return true;
    }

    public boolean updateVotingStatus(String voterId) {
        String query = "UPDATE voters SET has_voted = TRUE WHERE voter_id = ?";

        try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement pstmt = connection.prepareStatement(query)
        ) {
            pstmt.setString(1, voterId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean registerVote(String voterId, int candidateId) {
        String query = "INSERT INTO votes (voter_id, candidate_id) VALUES (?, ?)";

        try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement pstmt = connection.prepareStatement(query)
        ) {
            pstmt.setString(1, voterId);
            pstmt.setInt(2, candidateId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
