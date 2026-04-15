package org.arrays;

import java.util.*;

public class FindDuplicateElements {
    public static void main(String[] args) {
        int[] arr = {1,2,3,2,1};
        byUsingMap(arr);
        byUsingSet(arr);
    }
    public static void byUsingMap(int[] arr){
        Map<Integer,Integer> map = new HashMap<>();
        for(int i : arr){
            map.put(i,map.getOrDefault(i,0)+1);
        }
        for(int i : map.keySet()){
            if(map.get(i)>1){
                System.out.println("(_map_) duplicate ==O(n)==>"+i);
            }
        }
    }
    public static void byUsingSet(int[] arr){
        Set<Integer> unique = new HashSet<>();
        Set<Integer> duplicate = new HashSet<>();
        for(int i : arr){
            if(!unique.add(i)){
                duplicate.add(i);
            }
        }
        System.out.println(duplicate);
    }
}
