package org.strings;

public class CountNumberOfWords {
    public static void main(String[] args) {
        String str = "if you stop learning you will feel regrate some day";
        String [] s = str.split(" ");
        int count = 0;
        for(String st : s){
            count++;
        }

        System.out.println("no of worda in a string::"+count +" "+ s.length);
    }
}
