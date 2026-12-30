package service;

import java.util.LinkedHashMap;
import java.util.Map;

import model.Voter;
import model.Candidate;

public class VotingService {

    private static Map<String, Integer> voteCounts =
            new LinkedHashMap<>();

    public static String castVote(Voter voter, String candidateId) {

        // Check election status
        if (!ElectionService.isElectionActive()) {
            return "ELECTION_NOT_ACTIVE";
        }

        // Check voter approval
        if (!voter.isVerified()) {
            return "VOTER_NOT_APPROVED";
        }

        // Check duplicate voting
        if (voter.hasVoted()) {
            return "ALREADY_VOTED";
        }

        // Find the selected candidate
        Candidate selectedCandidate = null;

        for (Candidate candidate : CandidateService.getCandidates()) {

            if (candidate.getCandidateId().equals(candidateId)
                    && candidate.isVerified()) {

                selectedCandidate = candidate;
                break;
            }
        }

        if (selectedCandidate == null) {
            return "INVALID_CANDIDATE";
        }

        // Record vote
        voteCounts.put(
            candidateId,
            voteCounts.getOrDefault(candidateId, 0) + 1
        );

        voter.setHasVoted(true);

        return "SUCCESS";
    }

    // Get results only after election ends
    public static Map<String, Integer> getResults() {

        if (!ElectionService.isElectionEnded()) {
            return new LinkedHashMap<>();
        }

        return new LinkedHashMap<>(voteCounts);
    }
}