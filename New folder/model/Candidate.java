// File: model/Candidate.java
package model;

public class Candidate {
    private int candidateId;
    private String name;
    private String party;
    private int voteCount;
    
    // Default constructor
    public Candidate() {}
    
    // Parameterized constructor
    public Candidate(int candidateId, String name, String party, int voteCount) {
        this.candidateId = candidateId;
        this.name = name;
        this.party = party;
        this.voteCount = voteCount;
    }
    
    // Getters and Setters
    public int getCandidateId() {
        return candidateId;
    }
    
    public void setCandidateId(int candidateId) {
        this.candidateId = candidateId;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getParty() {
        return party;
    }
    
    public void setParty(String party) {
        this.party = party;
    }
    
    public int getVoteCount() {
        return voteCount;
    }
    
    public void setVoteCount(int voteCount) {
        this.voteCount = voteCount;
    }
    
    @Override
    public String toString() {
        return "Candidate [ID=" + candidateId + ", Name=" + name + 
               ", Party=" + party + ", Votes=" + voteCount + "]";
    }
}