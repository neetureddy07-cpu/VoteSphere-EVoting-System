package service;

public class ElectionService {

    private static boolean electionActive = false;
    private static boolean electionEnded = false;

    public static void startElection() {
        electionActive = true;
        electionEnded = false;
    }

    public static void endElection() {
        electionActive = false;
        electionEnded = true;
    }

    public static boolean isElectionActive() {
        return electionActive;
    }

    public static boolean isElectionEnded() {
        return electionEnded;
    }
}