package service;

import java.util.ArrayList;
import model.Candidate;

public class CandidateService {

    private static ArrayList<Candidate> candidates = new ArrayList<>();
    private static int candidateCount = 1001;

public static String generateCandidateId() {
    return "C" + candidateCount++;
}
    public static ArrayList<Candidate> getCandidates() {
        return candidates;
    }

    public static void addCandidate(Candidate candidate) {
        candidates.add(candidate);
    }

    public static void approveCandidate(String candidateId) {
        for (Candidate candidate : candidates) {
            if (candidate.getCandidateId().equals(candidateId)) {
                candidate.setVerified(true);
                break;
            }
        }
    }

    public static void rejectCandidate(String candidateId) {
        candidates.removeIf(candidate ->
            candidate.getCandidateId().equals(candidateId)
        );
    }
}