package org.kas.demos.Prac.CoderpatQuest.DAY51_09_02;

import java.util.Map;
import java.util.Stack;
import java.util.TreeMap;
//LC 726
/*
iven a string formula representing a chemical formula, return the count of each atom.

The atomic element always starts with an uppercase character, then zero or more lowercase letters, representing the name.

One or more digits representing that element's count may follow if the count is greater than 1. If the count is 1, no digits will follow.

For example, "H2O" and "H2O2" are possible, but "H1O2" is impossible.
Two formulas are concatenated together to produce another formula.

For example, "H2O2He3Mg4" is also a formula.
A formula placed in parentheses, and a count (optionally added) is also a formula.

For example, "(H2O2)" and "(H2O2)3" are formulas.
Return the count of all elements as a string in the following form: the first name (in sorted order), followed by its count (if that count is more than 1), followed by the second name (in sorted order), followed by its count (if that count is more than 1), and so on.

The test cases are generated so that all the values in the output fit in a 32-bit integer.



Example 1:

Input: formula = "H2O"
Output: "H2O"
Explanation: The count of elements are {'H': 2, 'O': 1}.
Example 2:

Input: formula = "Mg(OH)2"
Output: "H2MgO2"
Explanation: The count of elements are {'H': 2, 'Mg': 1, 'O': 2}.
Example 3:

Input: formula = "K4(ON(SO3)2)2"
Output: "K4N2O14S4"
Explanation: The count of elements are {'K': 4, 'N': 2, 'O': 14, 'S': 4}.
  */
class AtomCount {
    public static String countOfAtoms(String formula) {
        int n = formula.length();
        Stack<Map<String, Integer>> stack = new Stack<>();
        stack.push(new TreeMap<>()); // Use TreeMap to keep keys sorted automatically
        
        int i = 0;
        while (i < n) {
            char c = formula.charAt(i);
            
            if (c == '(') {
                // Push a new map for the new scope
                stack.push(new TreeMap<>());
                i++;
            } else if (c == ')') {
                // Get the counts from the current scope
                Map<String, Integer> top = stack.pop();
                i++;
                //K4(ON(SO3)2)2
                // Find the multiplier after the ')'
                int start = i;
                while (i < n && Character.isDigit(formula.charAt(i))) i++;
                int multiplier = (start < i) ? Integer.parseInt(formula.substring(start, i)) : 1;
                
                // Multiply and merge into the previous scope
                for (String key : top.keySet()) {
                    int count = top.get(key);
                    stack.peek().put(key, stack.peek().getOrDefault(key, 0) + count * multiplier);
                }
            } else {
                // Parse Element Name (Upper + lower)
                int start = i++;
                while (i < n && Character.isLowerCase(formula.charAt(i))) i++;
                String element = formula.substring(start, i);
                
                // Parse Element Count
                start = i;
                while (i < n && Character.isDigit(formula.charAt(i))) i++;
                int count = (start < i) ? Integer.parseInt(formula.substring(start, i)) : 1;
                
                // Add to the current scope
                stack.peek().put(element, stack.peek().getOrDefault(element, 0) + count);
            }
        }
        
        // Build the result string from the final map
        StringBuilder sb = new StringBuilder();
        Map<String, Integer> finalMap = stack.pop();
        for (String element : finalMap.keySet()) {
            sb.append(element);
            int count = finalMap.get(element);
            if (count > 1) sb.append(count);
        }
        
        return sb.toString();
    }

    public static void main(String[] args) {
        String str = "K4(ON(SO3)2)2";
        System.out.println(countOfAtoms(str));
    }
}