package org.arrays;

import java.util.*;

import static java.lang.reflect.Array.set;

public class LargeElement {
    public static void main(String[] args) {
        //O(n).............good
        Integer [] arr = {101,2,100,4,11,66,4,3,99};
        int ele = arr[0];
        for(int i =1;i< arr.length;i++){
            if(ele<arr[i]){
                ele = arr[i];
            }
        }
        System.out.println("O(n)==========>"+ele);
        //O(n log l) ......moderate
        PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());
        pq.addAll(Arrays.asList(arr));
        System.out.println("O(n log n) =======>"+pq.peek());
    }
    }

