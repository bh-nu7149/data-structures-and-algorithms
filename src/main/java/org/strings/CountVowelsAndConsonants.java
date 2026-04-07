package org.strings;

import java.util.Locale;

public class CountVowelsAndConsonants {
    public static void main(String[] args) {
        String str = "behave like a men";
        str=str.toLowerCase();
        int vowelCount = 0;
        int consonantCount = 0;
        int spaceCount = 0;
        for(int i = 0;i<str.length();i++){
            if(str.charAt(i) == 'a' || str.charAt(i) == 'e' || str.charAt(i) == 'i'
                    || str.charAt(i) == 'o' || str.charAt(i) == 'u'){
                vowelCount++;
            } else if (str.charAt(i)==' ') {
                spaceCount++;
            }else consonantCount++;
        }
        System.out.println(vowelCount+"  "+spaceCount+"  "+consonantCount);
    }
}
