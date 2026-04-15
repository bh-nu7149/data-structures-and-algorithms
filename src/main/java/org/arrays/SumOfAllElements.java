package org.arrays;

public class SumOfAllElements {
    public static void main(String[] args) {
        Integer [] arr = {10,20,30,40,50};
        int sum = 0;
        for(int i = 0;i<arr.length;i++){
            sum = sum+arr[i];
        }
        System.out.println(sum);
        System.out.println("=========================");
        int sum1 = 0;
        try{
            int i = 0;
            while(true){
                sum1 = sum1+arr[i];
                i++;
            }
        }catch (Exception e){
            System.out.println(sum1);
        }
        System.out.println("====================");
       int sum2 = 0;
        for(Integer a : arr){
            sum2=sum2+a;
        }
        System.out.println(sum2);
    }
}
