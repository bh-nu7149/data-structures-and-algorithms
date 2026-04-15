package org.arrays;

import java.util.Arrays;

public class MergeTwoArraysInSortOrder {
    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 7};
        int[] brr = {1, 2, 4, 6,8};
        int[] crr = new int[arr.length + brr.length];
        mergeArray(arr,brr,crr);
    }
    public static void mergeArray(int[] arr, int[] brr, int[] crr){
        int i = 0,j=0,k=0;
        while(i<arr.length && j<brr.length){
            if(arr[i]<=brr[j]){
                crr[k++] = arr[i++];
            }else crr[k++] = brr[j++];
        }
        while(i<arr.length){
            crr[k++] = arr[i++];
        }
        while (j<brr.length){
            crr[k++] = brr[j++];
        }
        System.out.println(Arrays.toString(crr));
    }
}
