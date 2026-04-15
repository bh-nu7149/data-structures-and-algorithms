package org.arrays;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class FindUniqueElements {
    public static void main(String[] args) {
        int[] arr = {1,2,3,2,1,4,1};
        findUnique(arr);
        usingMap(arr);
        byUsingSet(arr);
    }
    public static void findUnique(int[] arr){
        boolean[] flag = new boolean[arr.length];
        for(int i = 0;i<arr.length;i++){
            if(flag[i]) continue;
            for(int j = i+1;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    flag[j] = true;
                    flag[i] = true;
                }
            }
            if(!flag[i]){
                System.out.println("unique===O(n^2)==> ::"+arr[i]);
            }
        }
    }
    public static void usingMap(int[] arr){
        Map<Integer,Integer> map = new HashMap<>();
        for(int num : arr){
            map.put(num,map.getOrDefault(num,0)+1);
        }
       for(int num : map.keySet()){
           if(map.get(num)==1)
               System.out.println("(_map_)unique===O(n)==>::"+num);
       }
    }
    public static void byUsingSet(int[] arr){
        Set<Integer> unique = new HashSet<>();
        Set<Integer> duplicate = new HashSet<>();

        for(int a : arr){
            if(unique.contains(a)){
                duplicate.add(a);
            }else unique.add(a);
        }
           for(int a : unique){
               if(!duplicate.contains(a)){
                   System.out.println("(_set_)using==O(n)==>"+a);
               }
           }
    }
}
