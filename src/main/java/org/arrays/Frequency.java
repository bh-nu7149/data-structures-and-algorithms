package org.arrays;

import java.util.*;

public class Frequency {
    public static void frequency(int arr[]){
        boolean[] flag = new boolean[arr.length];
     for(int i = 0;i<arr.length;i++){
         if(flag[i]) continue;
         int count = 1;
         for(int j = i+1;j<arr.length;j++){
             if(arr[i] == arr[j]){
                 count++;
                 flag[j] = true;
             }
         }
         System.out.println(arr[i]+"==O(n^2)===>"+count);
     }
    }
    public static void byUsingMap(int[] arr){

        Map<Integer, Integer> map1 = new HashMap<>();
        HashMap<Integer,Integer> map2 = new HashMap<>();
        int count = 1;
        for(Integer a : arr){
          if(map1.containsKey(a)){
              map1.put(a,map1.get(a)+1);
          }else {
              map1.put(a, 1);
          }

          //or By using getOrDefault();
            map2.put(a, map2.getOrDefault(a,0)+1);

        }
        System.out.println("using Map O(n)====>"+map1);
        System.out.println("using Map GetOrDefault() O(n)====>"+map2);
    }

    public static void byUsingSet(int[] arr){
        Set<Integer> set = new TreeSet<>();
        for(int num : arr){
            set.add(num);
        }
        for(int val : set){
            int count = 0;
            for(int a : arr){
                if(a==val)
                    count++;
            }
            System.out.println(val+"==O(n^2)=====>"+count);
        }
    }

    public static void main(String[] args) {
        int [] arr = {2,3,4,1,3,2,4};
        frequency(arr);
        byUsingMap(arr);
        byUsingSet(arr);
    }
}
