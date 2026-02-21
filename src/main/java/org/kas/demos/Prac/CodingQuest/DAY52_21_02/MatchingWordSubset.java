package org.kas.demos.Prac.CodingQuest.DAY52_21_02;

import java.util.*;

public class MatchingWordSubset {
    /**
     * Counts how many words from the array are subsequences of string s.
     * Uses a bucket-based approach for O(S + total_length_of_words) complexity.
     */
    public int numMatchingSubseq(String s, String[] words) {
       int result =0;
       Map<String,Integer> countMap  = new HashMap<>();
       for(String str:words){
        countMap.put(str, countMap.getOrDefault(str,0)+1);
       }

       for(String wrd:words){
           char[] chArr = wrd.toCharArray();
           int i=0,j=0;
           while(i< chArr.length && j< s.length()){
               if(chArr[i] == s.charAt(j)){
                   i++;
                   j++;
               }
               else{
                   j++;
               }
           }
           if(i == chArr.length)
               result += countMap.get(wrd);
       }

        return result;

    }




    public static void main(String[] args) {
        MatchingWordSubset solution = new MatchingWordSubset();

        // Example 1
        String s1 = "abcde";
        String[] words1 = {"a", "bb", "acd", "ace"};
        System.out.println("Example 1 Output: " + solution.numMatchingSubseq(s1, words1)); // Expected: 3

        // Example 2
        String s2 = "dsahjpjauf";
        String[] words2 = {"ahjpjau", "ja", "ahbwzgqnuk", "tnmlanowax"};
        System.out.println("Example 2 Output: " + solution.numMatchingSubseq(s2, words2)); // Expected: 2
    }
}
