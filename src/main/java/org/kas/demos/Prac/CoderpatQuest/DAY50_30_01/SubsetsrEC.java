package org.kas.demos.Prac.CoderpatQuest.DAY50_30_01;

import java.util.ArrayList;
import java.util.List;

public class SubsetsrEC {
    List<List<Integer>> res =new ArrayList<>();
    static void findSubset(int[] inp,List<Integer> curr,int ind){
        //List<List<Integer>> res = new ArrayList<>();
        //[],[1],[2],[1,2],[3],[1.3],[2,3],[1,2,3]


            System.out.println(curr);

            for(int i=ind;i<inp.length;i++) {

                curr.add(inp[i]);
                findSubset(inp, curr,i+1);
                curr.remove(curr.size() - 1);
                //res.add(new ArrayList<>());
            }

    }
    public static void main(String[] args) {
        int[] inp = {1,2,3};
        List<Integer> curr = new ArrayList<>();


            findSubset(inp,curr,0);


    }
}
