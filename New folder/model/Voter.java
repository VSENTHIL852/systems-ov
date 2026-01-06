// File: model/Voter.java
package model;

public class Voter {
    private String voterId;
    private String name;
    private String password;
    private String email;
    private boolean hasVoted;
    
    // Default constructor
    public Voter() {}
    
    // Parameterized constructor
    public Voter(String voterId, String name, String password, String email, boolean hasVoted) {
        this.voterId = voterId;
        this.name = name;
        this.password = password;
        this.email = email;
        this.hasVoted = hasVoted;
    }
    
    // Getters and Setters
    public String getVoterId() {
        return voterId;
    }
    
    public void setVoterId(String voterId) {
        this.voterId = voterId;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public boolean isHasVoted() {
        return hasVoted;
    }
    
    public void setHasVoted(boolean hasVoted) {
        this.hasVoted = hasVoted;
    }
    
    @Override
    public String toString() {
        return "Voter [ID=" + voterId + ", Name=" + name + ", Has Voted=" + hasVoted + "]";
    }
}