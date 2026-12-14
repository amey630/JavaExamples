package com.amey.problems;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/*
Input: s1 = "geeks"  s2 = "kseeg"
Output: true
Explanation: Both the string have same characters with same frequency. So, they are anagrams.

Input: s1 = "allergy", s2 = "allergyy"
Output: false
Explanation: Although the characters are mostly the same, s2 contains an extra 'y' character. Since the frequency of characters differs, the strings are not anagrams.
*/
public class Anagram {
    static void main() {

        String s1 = "geeks";
        String s2 = "kseeg";

        //Approach 1 - by sort
        char[] arr1 = s1.toCharArray();
        char[] arr2 = s2.toCharArray();

        Arrays.sort(arr1);
        Arrays.sort(arr2);

        System.out.println("Approach 1 - By sort = " + Arrays.equals(arr1, arr2));

        //Approach 2 - HashMap
        // character frequencies
        HashMap<Character, Integer> charCount = new HashMap<>();

        for (char c : arr1){
            charCount.put(c, charCount.getOrDefault(c, 0) + 1);
        }

        for (char c : arr2){
            charCount.put(c, charCount.getOrDefault(c, 0) - 1);
        }

        boolean isAnagram = true;
        for(Map.Entry<Character, Integer> entry: charCount.entrySet()){
            if(entry.getValue() != 0){
                isAnagram = false;
                break;
            }
        }

        System.out.println("Approach 2 - By HashMap = " + isAnagram);

    }

}
