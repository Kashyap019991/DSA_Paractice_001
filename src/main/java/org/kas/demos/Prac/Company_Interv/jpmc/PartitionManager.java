package org.kas.demos.Prac.Company_Interv.jpmc;
/*
The storage drive isn't being used efficiently because the data is scattered across many partitions.
 Each partition has some space already used under maximum capacity.
 Rearrange the data so that it takes up the fewest possible partitions.
 Find the minimum number of partitions needed. For example, input n equal to 5 partitions,
 used equal to 3, 2, 1, 3, 1. Total capacity equal to 3, 5, 3, 5, 5. Output equal to 2.
 */
import java.util.Arrays;
import java.util.Collections;

public class PartitionManager {
    public static int getMinPartitions(int[] used, int[] capacity) {
        // 1. Calculate the total data that needs to be stored
        long totalData = 0;
        for (int val : used) {
            totalData += val;
        }

        // 2. Sort the capacities in descending order
        // We use Integer wrapper to easily use Collections.reverseOrder()
        Integer[] capacityObj = Arrays.stream(capacity).boxed().toArray(Integer[]::new);
        Arrays.sort(capacityObj, Collections.reverseOrder());

        // 3. Count how many partitions are needed from largest to smallest
        int partitionCount = 0;
        long currentSum = 0;

        for (int cap : capacityObj) {
            currentSum += cap;
            partitionCount++;
            
            // Stop once we have enough capacity to hold all data
            if (currentSum >= totalData) {
                break;
            }
        }

        return partitionCount;
    }

    public static void main(String[] args) {
        int[] used = {3, 2, 1, 3, 1};
        int[] capacity = {3, 5, 3, 5, 5};

        int result = getMinPartitions(used, capacity);
        System.out.println("Minimum partitions needed: " + result); // Output: 2
    }
}
