package org.arrays;

import java.util.Arrays;
import java.util.Set;
import java.util.TreeSet;

public class RemoveDuplicates {
    public static void main(String[] args) {
        int[] arr = {1,3,4,5,6,2,3,1};
        byUsingSet(arr);
        removeDuplicates(arr);
    }
    public static void byUsingSet(int[] arr){
        Set<Integer> set = new TreeSet<>();
        for(int num : arr){
            set.add(num);
        }
        System.out.println(set);
    }
    public static void removeDuplicates(int[] arr){
        Arrays.sort(arr);
        int k = 0;
        for(int i=0;i<arr.length-1;i++){
            if(arr[i]!=arr[i+1]){
                arr[k++] = arr[i];
            }
        }
        arr[k++] = arr[arr.length-1];
        int[] result = Arrays.copyOfRange(arr,0,k);
        System.out.println(Arrays.toString(result));
    }
}
