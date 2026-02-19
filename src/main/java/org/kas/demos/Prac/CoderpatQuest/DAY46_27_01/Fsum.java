package org.kas.demos.Prac.CoderpatQuest.DAY46_27_01;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Fsum {

    static List<List<Integer>> findFourSum(int[] elems, int target){
        List<List<Integer>> res = new ArrayList<>();

        Arrays.sort(elems);
        int n = elems.length;
        //2,3,4,5,7,8,10 n=7-3
        for(int i=0;i<n-3;i++){
            for(int j=i+1;j<n-2;j++){
                int left = j+1;
                int right = n-1;

                while(left < right){
                    int totSum = elems[i] + elems[j] + elems[left] +elems[right];
                    //System.out.println(i +" "+j+" "+left +" "+right);
                    if(totSum == target)
                    {
                        /*
                        List<Integer> temp = new ArrayList<>();
                        temp.add(elems[i]);
                        temp.add(elems[j]);
                        temp.add(elems[left]);
                        temp.add(elems[right]);//TODO: shortern
                        */

                        res.add(Arrays.asList(elems[i],elems[j],elems[left],elems[right]));
                        left++;
                        right--;
                    }
                    else if(totSum < target){
                        left++;
                    }
                    else if(totSum > target){
                        right--;
                    }

                }
            }
        }
        return res;

    }
    public static void main(String[] args) {
        int[] elems = {10,2,3,1,6,4,5,7,8};
        int target = 12;

        // no duplicate included
        // sort first
        List<List<Integer>> res = findFourSum(elems,target);

        for(List<Integer> curr:res){
            System.out.println(curr);
        }

    }

}
