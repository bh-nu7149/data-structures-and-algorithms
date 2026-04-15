package org.arrays;

import java.util.Arrays;
import java.util.Set;
import java.util.TreeSet;

public class SecondSmallest {
    //total four approaches.................
    public static void main(String[] args) {
        Integer [] arr = {4,22,34,663,23,24,3,0,1,-1,-2};
        int fSmall = Integer.MAX_VALUE;
        int sSmall = Integer.MAX_VALUE;
        for(int i : arr){
            if(i<fSmall){
                sSmall = fSmall;
                fSmall= i;
            } else if (i>fSmall && i<sSmall) {
                sSmall = i;
            }
        }
        System.out.println("O(n)=======>"+"firstSmall :"+fSmall+"   "+"second small ::"+sSmall);
        //using TreeSet............
        Set<Integer> set = new TreeSet<>(Arrays.asList(arr));
        int count = 1;
        System.out.println(set);
        for(int i : set){
            if(count==2){
                System.out.println("O(n log n)======>)"+"second small"+i);
                break;
            }
            count++;
        }
      //using arrays sort method................
        Arrays.sort(arr);
        for(int i = 1;i<arr.length-1;i++){
            if(arr[i] != arr[i+1]){
                System.out.println("O(n log n)=======>"+"second small::"+arr[i]);
                break;
            }
        }
       // two pass approach..........
        int small = Integer.MAX_VALUE;
        for(int a : arr){
            if(a<small){
                small = a;
            }
        }
        int secSmall = Integer.MAX_VALUE;
        for(int a : arr){
            if(a>small && a<secSmall){
                secSmall = a;
            }
        }
        System.out.println("O(n)======>"+"secondSmall ::"+secSmall);
    }
}
