package org.arrays;

public class SumOfEvenAndOdd {
    public static void main(String[] args) {
        int arr [] = {22,34,55,66,12,11};
        int evenSum = 0,oddSum = 0;
        for(int i : arr){
            if(i%2==0){
                evenSum=evenSum+i;
            }else oddSum=oddSum+i;
        }
        System.out.println("sumOfEven::"+evenSum);
        System.out.println("sumOfOdd::"+oddSum);
    }
}
