package org.strings;

import java.util.Arrays;

public class ReverseString {
    public static void main(String[] args) {
        String str = "be good do good";
        char [] ch = str.toCharArray();
        int start = 0;
        int end = ch.length-1;
        while(start<end){
            char temp = ch[start];
            ch[start] = ch[end];
            ch[end] = temp;
            start++;
            end--;
        }
        String res = "";
       for(char c : ch){
           res = res+c;
       }
        System.out.println(res);
    }
}
