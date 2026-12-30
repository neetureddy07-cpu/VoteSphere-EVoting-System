package service;

import java.util.ArrayList;
import model.Voter;

public class VoterService {

    private static ArrayList<Voter> voters = new ArrayList<>();
    private static int voterCount = 1001;

    public static String registerVoter(
            String name, int age, String email,
            String mobile, String username, String password,
            String idProofType, String idProofNumber,
            String idProofFile) {

        // Check duplicate details
        for (Voter voter : voters) {

            if (voter.getUsername().equalsIgnoreCase(username)) {
                return "USERNAME_EXISTS";
            }

            if (voter.getEmail().equalsIgnoreCase(email)) {
                return "EMAIL_EXISTS";
            }

            if (voter.getMobile().equals(mobile)) {
                return "MOBILE_EXISTS";
            }

            if (voter.getIdProofType().equalsIgnoreCase(idProofType)
                    && voter.getIdProofNumber().equalsIgnoreCase(idProofNumber)) {
                return "ID_PROOF_EXISTS";
            }
        }

        String voterId = "V" + voterCount++;

        Voter voter = new Voter(
            voterId, name, age, email, mobile,
            username, password, idProofType,
            idProofNumber, idProofFile
        );

        voters.add(voter);

        System.out.println("Voter Registered: " + voter.getVoterId());
        System.out.println("Total Voters: " + voters.size());

        return voterId;
    }

    public static ArrayList<Voter> getVoters() {
        return voters;
    }

    public static void approveVoter(String voterId) {
        for (Voter voter : voters) {
            if (voter.getVoterId().equals(voterId)) {
                voter.setVerified(true);
                break;
            }
        }
    }

    public static void rejectVoter(String voterId) {
        voters.removeIf(voter ->
            voter.getVoterId().equals(voterId)
        );
    }
}