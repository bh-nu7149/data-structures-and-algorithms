package org.strings;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicateString {

    public static void main(String[] args) {
        String str = "be good do good";
        Set<String> set = new LinkedHashSet<>(Arrays.asList(str.split(" ")));
        System.out.println(set);
    }
}
