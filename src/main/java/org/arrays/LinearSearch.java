package org.arrays;

public class LinearSearch {
    public static void main(String[] args) {
        int [] arr = {10,20,30,40,50,60};
        int key = 60;
        boolean flag = false;
        for(int i = 0;i<arr.length;i++){
            if(arr[i]==key){
                System.out.println("O(n)=====>"+i);
                flag=true;
                break;
            }
        }
        if(!flag) System.out.println("key is not found");
    }
}
