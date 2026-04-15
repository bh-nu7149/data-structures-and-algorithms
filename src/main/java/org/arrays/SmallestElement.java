package org.arrays;

import java.util.Arrays;
import java.util.PriorityQueue;

public class SmallestElement {
    public static void main(String[] args) {
        //O(n)........good.
        Integer arr [] = {4,2,44,2,3,55,2,};
        int min = arr[0];
        for(Integer a : arr){
            if(min>a){
                min=a;
            }
        }
        System.out.println("O(n)====>"+min);

        PriorityQueue<Integer> pq = new PriorityQueue<>(Arrays.asList(arr));
        System.out.println("O(n log n)=======>"+pq.peek());

    }
}
