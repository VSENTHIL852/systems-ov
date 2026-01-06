// File: OnlineVotingSystem.java

import dao.VoterDAO;
import dao.CandidateDAO;
import dao.AdminDAO;
import model.Voter;
import util.DBConnection;
import java.util.Scanner;

public class OnlineVotingSystem {
    
    private static Scanner scanner = new Scanner(System.in);
    private static VoterDAO voterDAO = new VoterDAO();
    private static CandidateDAO candidateDAO = new CandidateDAO();
    private static AdminDAO adminDAO = new AdminDAO();
    
    public static void main(String[] args) {
        // Test database connection
        if (!DBConnection.testConnection()) {
            System.err.println("Failed to connect to database. Please check your configuration.");
            return;
        }
        
        displayWelcomeBanner();
        
        boolean running = true;
        
        while (running) {
            try {
                int choice = displayMainMenu();
                
                switch (choice) {
                    case 1:
                        voterInterface();
                        break;
                    case 2:
                        adminInterface();
                        break;
                    case 3:
                        System.out.println("\nThank you for using the Online Voting System!");
                        System.out.println("Goodbye!");
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid choice! Please try again.");
                }
            } catch (Exception e) {
                System.err.println("An error occurred: " + e.getMessage());
                scanner.nextLine(); // Clear buffer
            }
        }
        
        // Close resources
        scanner.close();
        DBConnection.closeConnection();
    }
    
    /**
     * Displays welcome banner
     */
    private static void displayWelcomeBanner() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("              WELCOME TO ONLINE VOTING SYSTEM");
        System.out.println("                 Secure • Transparent • Efficient");
        System.out.println("=".repeat(70));
    }
    
    /**
     * Displays main menu and gets user choice
     * @return User's menu choice
     */
    private static int displayMainMenu() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("                    MAIN MENU");
        System.out.println("=".repeat(50));
        System.out.println("1. Voter Login");
        System.out.println("2. Admin Login");
        System.out.println("3. Exit");
        System.out.println("=".repeat(50));
        System.out.print("Enter your choice: ");
        
        return scanner.nextInt();
    }
    
    /**
     * Voter interface - handles voter login and voting process
     */
    private static void voterInterface() {
        scanner.nextLine(); // Clear buffer
        
        System.out.println("\n" + "=".repeat(50));
        System.out.println("                  VOTER LOGIN");
        System.out.println("=".repeat(50));
        
        System.out.print("Enter Voter ID: ");
        String voterId = scanner.nextLine().trim();
        
        System.out.print("Enter Password: ");
        String password = scanner.nextLine().trim();
        
        // Validate login
        Voter voter = voterDAO.validateLogin(voterId, password);
        
        if (voter == null) {
            System.out.println("\nInvalid credentials! Please try again.");
            return;
        }
        
        System.out.println("\nLogin successful! Welcome, " + voter.getName() + "!");
        
        // Check if voter has already voted
        if (voterDAO.hasVoted(voterId)) {
            System.out.println("\nYou have already cast your vote!");
            System.out.println("Thank you for participating in the election.");
            return;
        }
        
        // Display candidates
        candidateDAO.displayCandidates();
        
        // Get voting choice
        System.out.print("\nEnter the Candidate ID you want to vote for (0 to cancel): ");
        int candidateId = scanner.nextInt();
        scanner.nextLine(); // Clear buffer
        
        if (candidateId == 0) {
            System.out.println("Voting cancelled.");
            return;
        }
        
        // Validate candidate exists
        if (!candidateDAO.candidateExists(candidateId)) {
            System.out.println("Invalid Candidate ID! Please try again.");
            return;
        }
        
        // Confirm vote
        System.out.print("\nAre you sure you want to vote for Candidate ID " + 
                        candidateId + "? (yes/no): ");
        String confirmation = scanner.nextLine().trim().toLowerCase();
        
        if (!confirmation.equals("yes") && !confirmation.equals("y")) {
            System.out.println("Vote cancelled.");
            return;
        }
        
        // Cast vote (Transaction-like operation)
        try {
            // Update candidate vote count
            boolean voteSuccess = candidateDAO.castVote(candidateId);
            
            if (voteSuccess) {
                // Update voter status
                boolean statusUpdate = voterDAO.updateVotingStatus(voterId);
                
                if (statusUpdate) {
                    // Register vote in audit trail
                    voterDAO.registerVote(voterId, candidateId);
                    
                    System.out.println("\n" + "=".repeat(50));
                    System.out.println("         VOTE CAST SUCCESSFULLY!");
                    System.out.println("=".repeat(50));
                    System.out.println("Thank you for participating in the election!");
                    System.out.println("Your vote has been recorded securely.");
                } else {
                    System.out.println("Error updating voting status. Please contact admin.");
                }
            } else {
                System.out.println("Error casting vote. Please try again.");
            }
        } catch (Exception e) {
            System.err.println("An error occurred while casting vote: " + e.getMessage());
        }
    }
    
    /**
     * Admin interface - handles admin login and administrative functions
     */
    private static void adminInterface() {
        scanner.nextLine(); // Clear buffer
        
        // Admin login with MFA
        boolean loginSuccess = adminDAO.adminLogin(scanner);
        
        if (!loginSuccess) {
            return;
        }
        
        // Admin menu
        boolean adminSession = true;
        
        while (adminSession) {
            int choice = displayAdminMenu();
            
            switch (choice) {
                case 1:
                    candidateDAO.displayResults();
                    break;
                case 2:
                    adminDAO.displayVotingStatistics();
                    break;
                case 3:
                    displaySystemInfo();
                    break;
                case 4:
                    System.out.println("\nLogging out from admin panel...");
                    adminSession = false;
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
            
            if (adminSession && choice >= 1 && choice <= 3) {
                System.out.print("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }
    }
    
    /**
     * Displays admin menu
     * @return Admin's menu choice
     */
    private static int displayAdminMenu() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("                  ADMIN PANEL");
        System.out.println("=".repeat(50));
        System.out.println("1. View Voting Results");
        System.out.println("2. View Voting Statistics");
        System.out.println("3. View System Information");
        System.out.println("4. Logout");
        System.out.println("=".repeat(50));
        System.out.print("Enter your choice: ");
        
        return scanner.nextInt();
    }
    
    /**
     * Displays system information
     */
    private static void displaySystemInfo() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("                  SYSTEM INFORMATION");
        System.out.println("=".repeat(60));
        System.out.println("System Name:       Online Voting System");
        System.out.println("Version:           1.0");
        System.out.println("Database:          MySQL");
        System.out.println("Technology:        Java + JDBC");
        System.out.println("Security Features: Role-Based Access Control (RBAC)");
        System.out.println("                   OTP-Based Multi-Factor Authentication");
        System.out.println("                   SQL Injection Prevention");
        System.out.println("                   One-Vote-Per-Voter Enforcement");
        System.out.println("=".repeat(60));
    }
}