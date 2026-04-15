package org.arrays;

import java.util.Arrays;

public class BinarySearch {
    public static void main(String[] args) {
        int[] arr = {23,21,55,32,64,2};
        int key = 32;
        int[] res = sorting(arr);
        //int result = binarySearch();
       // if(result>0){
       //     System.out.println(result);
        //}else System.out.println("key didn't found......");
    }
    public static int binarySearch(int[] arr, int key){
        System.out.println(Arrays.toString(arr));
        int start = 0,end=arr.length-1,mid = 0;
        while(start<=end){
            mid = (start+end)/2;
           if(arr[mid] == key){
               return mid;
           } else if (key<arr[mid]) {
               end = mid-1;
           }else start = mid+1;
        }
        return -1;
    }
    public static int[] sorting(int[] arr){
        for(int i =0;i<arr.length-1;i++){
            for(int j = 0;j< arr.length-i-1;j++){
                if(arr[j]>arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
            System.out.println("O(log n)======>"+Arrays.toString(arr));
        }
        return arr;
    }
}
