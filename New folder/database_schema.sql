-- MySQL Database Schema for Online Voting System

CREATE DATABASE IF NOT EXISTS online_voting_system;
USE online_voting_system;

-- Table: voters
CREATE TABLE voters (
    voter_id VARCHAR(20) PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    password VARCHAR(100) NOT NULL,
    email VARCHAR(100),
    has_voted BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Table: candidates
CREATE TABLE candidates (
    candidate_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    party VARCHAR(100),
    vote_count INT DEFAULT 0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Table: admin
CREATE TABLE admin (
    admin_id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Table: votes (for audit trail)
CREATE TABLE votes (
    vote_id INT AUTO_INCREMENT PRIMARY KEY,
    voter_id VARCHAR(20),
    candidate_id INT,
    vote_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (voter_id) REFERENCES voters(voter_id),
    FOREIGN KEY (candidate_id) REFERENCES candidates(candidate_id)
);

-- Insert sample voters
INSERT INTO voters (voter_id, name, password, email, has_voted) VALUES
('V001', 'John Doe', 'pass123', 'john@example.com', FALSE),
('V002', 'Jane Smith', 'pass123', 'jane@example.com', FALSE),
('V003', 'Mike Johnson', 'pass123', 'mike@example.com', FALSE),
('V004', 'Sarah Williams', 'pass123', 'sarah@example.com', FALSE),
('V005', 'David Brown', 'pass123', 'david@example.com', FALSE);

-- Insert sample candidates
INSERT INTO candidates (name, party, vote_count) VALUES
('Alice Anderson', 'Progressive Party', 0),
('Bob Baker', 'Democratic Alliance', 0),
('Carol Carter', 'Independent', 0),
('Daniel Davis', 'Reform Party', 0);

-- Insert admin user
INSERT INTO admin (username, password, email) VALUES
('admin', 'admin123', 'admin@votingsystem.com');

-- Create index for faster queries
CREATE INDEX idx_voter_status ON voters(has_voted);
CREATE INDEX idx_candidate_votes ON candidates(vote_count DESC);