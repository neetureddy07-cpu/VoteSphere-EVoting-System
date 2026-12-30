package model;

public class Voter {

    private String voterId;
    private String name;
    private int age;
    private String email;
    private String mobile;
    private String username;
    private String password;

    private String idProofType;
    private String idProofNumber;
    private String idProofFile;

    private boolean hasVoted;
    private boolean verified;

    public Voter(String voterId, String name, int age,
                 String email, String mobile,
                 String username, String password,
                 String idProofType, String idProofNumber,
                 String idProofFile) {

        this.voterId = voterId;
        this.name = name;
        this.age = age;
        this.email = email;
        this.mobile = mobile;
        this.username = username;
        this.password = password;

        this.idProofType = idProofType;
        this.idProofNumber = idProofNumber;
        this.idProofFile = idProofFile;

        this.hasVoted = false;
        this.verified = false;
    }

    public String getVoterId() {
        return voterId;
    }

    public String getName() {
        return name;
    }

    public String getUsername() {
        return username;
    }
    public int getAge() {
    return age;
}

public String getEmail() {
    return email;
}

public String getMobile() {
    return mobile;
}

    public String getPassword() {
        return password;
    }

    public String getIdProofType() {
        return idProofType;
    }

    public String getIdProofNumber() {
        return idProofNumber;
    }

    public String getIdProofFile() {
        return idProofFile;
    }

    public boolean hasVoted() {
        return hasVoted;
    }

    public void setHasVoted(boolean hasVoted) {
        this.hasVoted = hasVoted;
    }

    public boolean isVerified() {
        return verified;
    }

    public void setVerified(boolean verified) {
        this.verified = verified;
    }
}