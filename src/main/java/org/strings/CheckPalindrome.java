package org.strings;

public class CheckPalindrome {
    public static void main(String[] args) {
        String str = "madam";
        int start = 0,end=str.length()-1;
        while(start<end){
            if(str.charAt(start) != str.charAt(end)){
                System.out.println("its not a palindrome");
                return;
            }
            start++;
            end--;
        }
        System.out.println("its a palindrome string");
    }
}
