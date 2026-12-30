package model;

public class Candidate {

    private String candidateId;
    private String name;
    private String party;
    private String username;
    private String password;
    private boolean verified;

    public Candidate(String candidateId, String name, String party,
                     String username, String password) {

        this.candidateId = candidateId;
        this.name = name;
        this.party = party;
        this.username = username;
        this.password = password;
        this.verified = false;
    }

    public String getCandidateId() {
        return candidateId;
    }

    public String getName() {
        return name;
    }

    public String getParty() {
        return party;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public boolean isVerified() {
        return verified;
    }

    public void setVerified(boolean verified) {
        this.verified = verified;
    }
}