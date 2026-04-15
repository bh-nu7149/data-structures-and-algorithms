package org.arrays;

import java.util.Arrays;

public class SelectionSort {
    public static void main(String[] args) {
        int[] arr = {6,3,5,8,3,4};
        selectionSort(arr);
    }
    public static void selectionSort(int[] arr){
        for(int i = 0;i<arr.length;i++){
            int minValue = i;
            for(int j = i+1;j<arr.length;j++){
                if(arr[j]<arr[minValue]){
                    minValue = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[minValue];
            arr[minValue] = temp;
        }
        System.out.println(Arrays.toString(arr));
    }
}

