package org.arrays;

import java.util.Arrays;

public class RotateArrayRightByKPositions {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        int k = 2;
        rightRotation(arr,k);
    }
    public static void rightRotation(int[] arr,int k){
        int n = arr.length;
        k=k%n;
        for(int i = 0;i<k;i++){
            int temp = arr[arr.length-1];
            for(int j = arr.length-1;j>0;j--){
                arr[j] = arr[j-1];
            }
            arr[0] = temp;
        }
        System.out.println(Arrays.toString(arr));
    }
}
