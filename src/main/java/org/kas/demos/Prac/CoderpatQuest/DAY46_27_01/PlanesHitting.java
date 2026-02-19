package org.kas.demos.Prac.CoderpatQuest.DAY46_27_01;

import java.util.Arrays;

public class PlanesHitting {
    public static void main(String[] args) {
        int[] startHeight = {1,2,4,8};
        int[] decentRate = {1,1,2,2};

        //how many planes you can hit, you can hit 1planes per sec.
        int n= startHeight.length;
        double[] timeToDown = new double[n];

        for(int i=0;i<n;i++){
            timeToDown[i] = Math.ceil((double)startHeight[i]/(double)decentRate[i]);
        }//1,2,2,4
        Arrays.sort(timeToDown);
        int currSec=0,count=0;
        for(int i=0;i<n;i++){

            if(timeToDown[i] > currSec)//we can hit that planes at currTime
                // not equal as it already landed
            {
                count++;
                currSec++;//1>=0 =>1, 2>=1 =>2 2>2 => 2 , 4>3 ==>4
            }
        }

        System.out.println(count);
    }

}
