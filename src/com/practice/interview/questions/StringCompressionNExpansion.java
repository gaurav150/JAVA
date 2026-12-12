package com.practice.interview.questions;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class StringCompressionNExpansion {

    public static void main(String[] args) {
        System.out.println("result is without hashmap -->>> " +
                StringCompressionNExpansion.compressionOfString("aabbbccccctttttt"));
        System.out.println("result with hashmap -->>>>  " +
                StringCompressionNExpansion.compressionOfStringUsingHash("aabbbccccctttttt"));

        System.out.println("result is without hashmap for expanding ->> " +
                StringCompressionNExpansion.expansionOfString("a5b7c1d9"));

        System.out.println("result with Linkedhashmap -->>>>  "+
                StringCompressionNExpansion.expansionOfStringUsingLinkedHashMap("a3b6c0d5"));
    }

    /**
     * without HashMap
     *
     * @return String
     */
    public static StringBuilder compressionOfString(String demo) {
        StringBuilder result = new StringBuilder();
        int count = 1;
        for (int i = 0; i < demo.length(); i++) {
            if (i + 1 < demo.length() && demo.charAt(i) == demo.charAt(i + 1)) {
                count++;
            } else {
                result.append(demo.charAt(i));
                result.append(count);
                count = 1;
            }

        }
        return result;
    }

    /**
     * Using HashMap
     *
     * @return String
     */
    public static StringBuilder compressionOfStringUsingHash(String demo) {

        Map<Character, Integer> map = new HashMap<>();

        for (char ch : demo.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        StringBuilder result = new StringBuilder();
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            result.append(entry.getKey());
            result.append(entry.getValue());
        }

        return result;
    }

    /**
     * Without HashMap
     *
     * @return String
     */
    public static String expansionOfString(String demo) {

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < demo.length(); i++) {
            char ch = demo.charAt(i);
            i++;
            int count = 0;
            while (i < demo.length() && Character.isDigit(demo.charAt(i))) {
                count = count * 10 + Character.getNumericValue(demo.charAt(i));
                i++;
            }
            i--;
            result.append(String.valueOf(ch).repeat(Math.max(0, count)));
        }
        return result.toString();
    }


    public static String expansionOfStringUsingLinkedHashMap(String demo) {

        LinkedHashMap<Character, Integer> map = new LinkedHashMap<>();

        for (int i = 0; i < demo.length(); i++) {

            char ch = demo.charAt(i);
            i++;

            int count = 0;

            while (i < demo.length() && Character.isDigit(demo.charAt(i))) {
                count = count * 10 + Character.getNumericValue(demo.charAt(i));
                i++;
            }

            i--;

            map.put(ch, count);
        }

        StringBuilder result = new StringBuilder();

        for (Map.Entry<Character, Integer> entry : map.entrySet()) {

            for (int i = 0; i < entry.getValue(); i++) {
                result.append(entry.getKey());
            }
        }

        return result.toString();
    }
}
