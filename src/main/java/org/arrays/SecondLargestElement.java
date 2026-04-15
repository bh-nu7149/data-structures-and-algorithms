package org.arrays;

import java.util.Arrays;
import java.util.Set;
import java.util.TreeSet;

public class SecondLargestElement {
    public static void main(String[] args) {
        Integer [] arr = {4,32,5,4,233,33};
        Set<Integer> set = new TreeSet<>(Arrays.asList(arr));
        System.out.println(set);

        int fLarge = arr[0];
        int sLarge = 0;
        for(int i = 1 ; i<arr.length;i++){
            if(fLarge<arr[i]){
                sLarge=fLarge;
                fLarge=arr[i];
            } else if (arr[i] < fLarge && arr[i]>sLarge) {
                sLarge = arr[i];
            }
        }
        System.out.println("first large :"+fLarge+"    "+"second large ::"+sLarge);
    }

}
