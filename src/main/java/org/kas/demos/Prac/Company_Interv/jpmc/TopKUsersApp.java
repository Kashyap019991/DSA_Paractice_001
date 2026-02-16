package org.kas.demos.Prac.Company_Interv.jpmc;

import java.util.*;

public class TopKUsersApp {
//How to fetch the Top K users that are logging into a website on a particular day
    /**
     * Finds the Top K users based on login frequency.
     */
    public static List<Map.Entry<String, Integer>> getTopK(List<String> logins, int k) {
        // 1. Build Frequency Map
        Map<String, Integer> frequencyMap = new HashMap<>();
        for (String user : logins) {
            frequencyMap.put(user, frequencyMap.getOrDefault(user, 0) + 1);
        }

        // 2. Use a Min-Heap (PriorityQueue)
        // We order by frequency (ascending). 
        // If frequencies are tied, we can sort by name (alphabetically).
        PriorityQueue<Map.Entry<String, Integer>> minHeap = new PriorityQueue<>(
            (a, b) -> a.getValue().equals(b.getValue()) 
                      ? b.getKey().compareTo(a.getKey()) 
                      : a.getValue() - b.getValue()
        );

        // 3. Keep only K elements in the heap
        for (Map.Entry<String, Integer> entry : frequencyMap.entrySet()) {
            minHeap.offer(entry);
            if (minHeap.size() > k) {
                minHeap.poll(); // Discard the entry with the lowest frequency
            }
        }

        // 4. Convert heap to list and sort descending
        List<Map.Entry<String, Integer>> result = new ArrayList<>(minHeap);
        result.sort((a, b) -> b.getValue().compareTo(a.getValue()));
        return result;
    }

    public static void main(String[] args) {
        // Mock data: Logins for "2025-02-15"
        List<String> dailyLogins = Arrays.asList(
            "alice", "bob", "alice", "charlie", "bob", 
            "alice", "david", "charlie", "alice", "eve"
        );

        int k = 3;
        List<Map.Entry<String, Integer>> topUsers = getTopK(dailyLogins, k);

        // Print Results
        System.out.println("--- Top " + k + " Users for Today ---");
        System.out.printf("%-10s | %-10s%n", "User ID", "Login Count");
        System.out.println("-----------------------------");
        
        for (Map.Entry<String, Integer> entry : topUsers) {
            System.out.printf("%-10s | %-10d%n", entry.getKey(), entry.getValue());
        }
    }
}
