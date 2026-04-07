package org.strings;

public class RemoveSpacesFromString {
    public static void main(String[] args) {
        String str = "rose flowers are blossom";
        String res1 = "";
        String res2 = "";
        for(int i = 0 ;i<str.length();i++){
            if(str.charAt(i) != ' '){
                res1=res1+str.charAt(i);
            }
        }
        System.out.println(res1);

        String [] s = str.split(" ");
        for(String s1 : s){
            res2=res2+s1;
        }
        System.out.println(res2);
    }
}
