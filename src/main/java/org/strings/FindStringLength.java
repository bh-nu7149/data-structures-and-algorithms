package org.strings;

public class FindStringLength {
    public static void main(String[] args) {
        String str = "no one can push you";
        int i = 0;
        while(i<str.length()){
            i++;
        }
        System.out.println("length  of the string is "+i);
        //===================================================
        int length = 0;
        try{
            while(true){
                str.charAt(length);
                length++;
            }
        }catch (Exception e){
            System.out.println("length of the string is ::"+length);
            //======================================================
            StringBuffer sb = new StringBuffer(str);
            System.out.println("length of string by using buffer ::"+sb.length());
            StringBuilder sbl = new StringBuilder(str);
            System.out.println("length of the string by using builder ::"+sbl.length());
        }
    }
}
