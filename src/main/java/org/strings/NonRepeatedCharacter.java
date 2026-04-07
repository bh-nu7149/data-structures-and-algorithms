package org.strings;

public class NonRepeatedCharacter {
    public static void main(String[] args) {
        String str = "Ayodyanagaram";
        str = str.toLowerCase();
        char [] ch = str.toCharArray();
        boolean [] flag = new boolean[ch.length];
        for(int i = 0;i<ch.length;i++){
            if(flag[i]) continue;
            boolean res = true;
            for(int j = i+1;j<ch.length;j++){
                if(ch[i] == ch[j]){
                    flag[j] = true;
                    res = false;
                }
            }
            if(res) System.out.print(ch[i]+" ");
        }

    }
}
