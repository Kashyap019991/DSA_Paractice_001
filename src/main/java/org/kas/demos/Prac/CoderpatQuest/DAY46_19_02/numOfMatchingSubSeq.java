package org.kas.demos.Prac.CoderpatQuest.DAY46_19_02;

import java.util.ArrayList;
import java.util.List;

/*
No. of matching subseq

Given a string s and an array of strings words, return the number of words[i] that is a subsequence of s.

A subsequence of a string is a new string generated from the original string with some characters (can be none) deleted without changing the relative order of the remaining characters.

For example, "ace" is a subsequence of "abcde".


Example 1:

Input: s = "abcde", words = ["a","bb","acd","ace"]
Output: 3
Explanation: There are three strings in words that are a subsequence of s: "a", "acd", "ace".
Example 2:

Input: s = "dsahjpjauf", words = ["ahjpjau","ja","ahbwzgqnuk","tnmlanowax"]
Output: 2


 */
class numOfMatchingSubSeq {
    public int numMatchingSubseq(String s, String[] words) {
        // Create 26 buckets (for 'a' - 'z')
        // Each bucket stores a list of (word, index_in_word)
        List<Node>[] buckets = new ArrayList[26];
        for (int i = 0; i < 26; i++) {
            buckets[i] = new ArrayList<>();
        }

        // Initialize buckets with all words waiting for their first character
        for (String word : words) {
            buckets[word.charAt(0) - 'a'].add(new Node(word, 0));
        }

        int count = 0;

        // Iterate through string s once
        for (char c : s.toCharArray()) {
            List<Node> currentBucket = buckets[c - 'a'];
            // Clear the current bucket and process its contents
            buckets[c - 'a'] = new ArrayList<>();

            for (Node node : currentBucket) {
                node.index++; // Move to the next character the word needs
                if (node.index == node.word.length()) {
                    count++; // Entire word was matched
                } else {
                    // Move the word to the bucket of its next required character
                    buckets[node.word.charAt(node.index) - 'a'].add(node);
                }
            }
        }

        return count;
    }

    // Helper class to track a word and our current progress within it
    class Node {
        String word;
        int index;

        Node(String word, int index) {
            this.word = word;
            this.index = index;
        }
    }
}