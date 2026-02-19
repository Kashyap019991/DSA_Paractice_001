package org.kas.demos.Prac.CoderpatQuest.DAY50_30_01;

public class LongestCommonPrefix {
    //Write a function to find the longest common prefix string amongst an array of strings.
    //
    //If there is no common prefix, return an empty string "".
    //
    //
    //
    //Example 1:
    //
    //Input: strs = ["flower","flow","flight"]
    //Output: "fl"
    //Example 2:
    //
    //Input: strs = ["dog","racecar","car"]
    //Output: ""
    //Explanation: There is no common prefix among the input strings.
    //


        public String longestCommonPrefix(String[] strs) {
            if(strs== null || strs.length == 0) return "";
            //["flower","flow","flight"]
            for(int i=0;i<strs[0].length();i++){

                for(int )
                char currChar = strs[0].length();
                if(currChar != strs[j].charAt[i]){
                    return strs[i].substring(j);
                }
            }
            return strs[0];
        }


}
