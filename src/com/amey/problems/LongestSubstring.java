package com.amey.problems;

import java.util.HashMap;
import java.util.Map;

public class LongestSubstring {

    static void main() {

        String s = "abcdabcdeabca:";
        //String s = "abcdebx:";
        String longest = "";

        Map<Character, Integer> lastVisChar = new HashMap<>();

        int first = 0;
        int last = 0;

        while (last<s.length()){
            if(lastVisChar.get(s.charAt(last)) != null || last == (s.length()-1)){
               // System.out.println(s.substring(first, last));
                if(longest.length()<s.substring(first, last).length()) {
                    longest = s.substring(first, last);
                }
                first = last;
                lastVisChar = new HashMap<>();
            }
            lastVisChar.put(s.charAt(last), last);

            last++;
        }

        System.out.println("longest = "+longest);



    }

}
