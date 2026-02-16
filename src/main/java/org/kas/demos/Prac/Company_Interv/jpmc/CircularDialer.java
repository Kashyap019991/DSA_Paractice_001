package org.kas.demos.Prac.Company_Interv.jpmc;
/*
Problem (telephone circular dial) You have a circular dial with digits 0,1,2,...,9
arranged in that order around the circle. The dial’s pointer starts at 0.
You are given a string s of digits (for example "8053") that you must dial in order.
You may rotate the pointer clockwise or counterclockwise.
Moving the pointer by one position (to an adjacent digit) costs 1.
Optionally, pressing a digit might cost 1 (if the problem counts presses).
I'll show both variants: rotation cost only and rotation + press cost.
Return the minimum total cost to input the whole string.
 */
public class CircularDialer {
    public static int getMinCost(String s, boolean countPresses) {
        int totalCost = 0;
        int currentDigit = 0; // Pointer starts at 0

        for (int i = 0; i < s.length(); i++) {
            int targetDigit = Character.getNumericValue(s.charAt(i));
            
            // Calculate absolute difference
            int diff = Math.abs(targetDigit - currentDigit);
            
            // Min of clockwise and counter-clockwise movement
            int moveCost = Math.min(diff, 10 - diff);
            
            totalCost += moveCost;
            
            // Optional: add 1 for the 'press' action
            if (countPresses) {
                totalCost += 1;
            }
            
            // Move pointer to the new position
            currentDigit = targetDigit;
        }
        
        return totalCost;
    }

    public static void main(String[] args) {
        String input = "8053";
        System.out.println("Rotation only: " + getMinCost(input, false)); // Output: 11
        System.out.println("Rotation + Press: " + getMinCost(input, true)); // Output: 15
    }
}
