package org.arrays;

import java.util.Arrays;

public class BubbleSort {
    public static void main(String[] args) {
        int[] arr = {56,33,76,23,96,56};
        bulleSort(arr);

    }
    public static void bulleSort(int[] arr){
        for(int i = 0;i<arr.length-1;i++){
            boolean flag = false;
            for(int j = 0;j<arr.length-1-i;j++){
                if(arr[j]>arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    flag = true;
                }
            }

            if(!flag){
                break;
            }
            System.out.println(Arrays.toString(arr));
        }
    }
}
