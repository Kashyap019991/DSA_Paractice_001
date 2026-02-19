package org.kas.demos.Prac.CoderpatQuest.DAY50_30_01;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

class StockPrice {
    // Stores timestamp -> price for O(1) retrieval and updates
    private Map<Integer, Integer> timestampToPrice;
    // Stores price -> count to track min/max across all timestamps in O(log N)
    private TreeMap<Integer, Integer> priceFrequency;
    private int latestTimestamp;

    public StockPrice() {
        timestampToPrice = new HashMap<>();
        priceFrequency = new TreeMap<>();
        latestTimestamp = 0;
    }

    public void update(int timestamp, int price) {
        // If timestamp already exists, remove the old price from frequency map
        if (timestampToPrice.containsKey(timestamp)) {
            int oldPrice = timestampToPrice.get(timestamp);
            priceFrequency.put(oldPrice, priceFrequency.get(oldPrice) - 1);
            if (priceFrequency.get(oldPrice) == 0) {
                priceFrequency.remove(oldPrice);
            }
        }

        // Update the timestamp and its new price
        timestampToPrice.put(timestamp, price);
        priceFrequency.put(price, priceFrequency.getOrDefault(price, 0) + 1);

        // Keep track of the latest timestamp observed
        latestTimestamp = Math.max(latestTimestamp, timestamp);
    }

    public int current() {
        // O(1) return of the latest recorded price
        return timestampToPrice.get(latestTimestamp);
    }

    public int maximum() {
        // O(log N) to get the largest key in TreeMap
        return priceFrequency.lastKey();
    }

    public int minimum() {
        // O(log N) to get the smallest key in TreeMap
        return priceFrequency.firstKey();
    }
	public static void main(String[] args) {
    StockPrice tracker = new StockPrice();

    // 1. Basic updates
    tracker.update(1, 10); // {1: 10}
    tracker.update(2, 5);  // {1: 10, 2: 5}
    
    System.out.println("Current: " + tracker.current()); // Expect 5
    System.out.println("Max: " + tracker.maximum());     // Expect 10
    System.out.println("Min: " + tracker.minimum());     // Expect 5

    // 2. Out-of-order update
    tracker.update(4, 15); // {1: 10, 2: 5, 4: 15}
    tracker.update(3, 20); // {1: 10, 2: 5, 3: 20, 4: 15}
    
    System.out.println("\nAfter out-of-order updates:");
    System.out.println("Current (latest timestamp 4): " + tracker.current()); // Expect 15
    System.out.println("Max: " + tracker.maximum());                          // Expect 20

    // 3. Correction (Update existing timestamp)
    // Changing price at timestamp 3 from 20 to 2
    tracker.update(3, 2); 
    
    System.out.println("\nAfter correction at timestamp 3:");
    System.out.println("Max (20 was removed): " + tracker.maximum()); // Expect 15
    System.out.println("Min (2 is now lowest): " + tracker.minimum()); // Expect 2
}
}