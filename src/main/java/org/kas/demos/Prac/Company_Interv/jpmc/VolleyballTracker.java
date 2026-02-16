package org.kas.demos.Prac.Company_Interv.jpmc;

import java.util.*;
/*
Create a system to monitor the scores of volleyball teams based on match outcomes.
 Develop a class that tracks team scores, allows efficient querying to find the
 team with the highest score after all match results have been recorded.
 Given an interface GameTracker, with the following functions:
void addMatch(String team1, String team2, String score);
 */
interface GameTracker {
    void addMatch(String team1, String team2, String score);
    String findFirst();
}

public class VolleyballTracker implements GameTracker {
    private final Map<String, Integer> teamScores = new HashMap<>();
    private final TreeMap<Integer, TreeSet<String>> scoreMap = new TreeMap<>(Collections.reverseOrder());

    @Override
    public void addMatch(String team1, String team2, String score) {
        String[] parts = score.split("-");
        int s1 = Integer.parseInt(parts[0].trim());
        int s2 = Integer.parseInt(parts[1].trim());

        updateScore(team1, s1);
        updateScore(team2, s2);
    }

    private void updateScore(String team, int pointsToAdd) {
        int oldScore = teamScores.getOrDefault(team, 0);
        int newScore = oldScore + pointsToAdd;

        if (teamScores.containsKey(team)) {
            scoreMap.get(oldScore).remove(team);
            if (scoreMap.get(oldScore).isEmpty()) {
                scoreMap.remove(oldScore);
            }
        }

        teamScores.put(team, newScore);
        scoreMap.computeIfAbsent(newScore, k -> new TreeSet<>()).add(team);
    }

    @Override
    public String findFirst() {
        if (scoreMap.isEmpty()) return null;
        // O(1) retrieval of the first element in the highest-score set
        return scoreMap.firstEntry().getValue().first();
    }

    public static void main(String[] args) {
        VolleyballTracker tracker = new VolleyballTracker();

        // Adding matches
        tracker.addMatch("Spikers", "Blockers", "3-1");
        tracker.addMatch("Aces", "Spikers", "2-3");
        tracker.addMatch("Blockers", "Aces", "0-3");

        // Current totals:
        // Spikers: 3 + 3 = 6
        // Aces: 2 + 3 = 5
        // Blockers: 1 + 0 = 1
        System.out.println("Top Team: " + tracker.findFirst()); // Expected: Spikers

        // Add a match to create a tie
        tracker.addMatch("Aces", "Titans", "1-0"); 
        // New totals: Aces: 6, Spikers: 6
        // Tie-break: "Aces" comes before "Spikers" alphabetically
        System.out.println("Top Team after tie: " + tracker.findFirst()); // Expected: Aces
    }
}
