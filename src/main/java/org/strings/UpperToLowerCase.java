package org.strings;

public class UpperToLowerCase {
    public static void main(String[] args) {
        String str = "Is There Any Problem Let Me Know";
        char [] ch = str.toCharArray();
        for(int i = 0;i<ch.length;i++){
            if(ch[i]>='a' && ch[i]<='z'){
                ch[i] = (char)(ch[i] - 32);
            } else if (ch[i]>='A' && ch[i]<='Z') {
                   ch[i] = (char)(ch[i]+32);
            }
        }
        String res = "";
        for(char c : ch){
            res=res+c;
        }
        System.out.println(res);
    }
}
