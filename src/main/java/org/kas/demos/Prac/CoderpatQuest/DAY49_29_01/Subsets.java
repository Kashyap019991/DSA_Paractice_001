package org.kas.demos.Prac.CoderpatQuest.DAY49_29_01;

import java.util.ArrayList;
import java.util.List;

public class Subsets {
    static List<List<Integer>> findSubset(int[] inp){
        List<List<Integer>> res = new ArrayList<>();
        //[],[1],[2],[1,2],[3],[1.3],[2,3],[1,2,3]

        res.add(new ArrayList<>());

        for(int num:inp){
            //get each sublist from curr res and add curr element
            List<List<Integer>> currRes = new ArrayList<>(res);
            for(int i=0;i<currRes.size();i++){

                List<Integer> updated = new ArrayList<>(currRes.get(i));
                updated.add(num);
                res.add(updated);
            }
        }
        return res;
    }
    public static void main(String[] args) {
        int[] inp = {1,2,3};
        List<List<Integer>> subsets =  findSubset(inp);

        for(List<Integer> currList: subsets){
            System.out.println(currList);
        }
    }
}
