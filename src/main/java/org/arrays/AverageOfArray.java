package org.arrays;

public class AverageOfArray {
    public static void main(String[] args) {
        int arr [] = {1,2,3,4,5};
        int sum = 0;
        int count = 0;
        for (int a : arr){
            sum = sum+a;
            count++;
        }
        System.out.println(sum/count);
    }
}
