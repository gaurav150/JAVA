package com.practice.interview.questions;

import java.util.HashMap;
import java.util.Map;

public class StringCompressionNExpansion {

    public static void main(String[] args) {
        System.out.println("result is without hashmap"+StringCompressionNExpansion.compressionOfString("aabbbccccctttttt"));
        System.out.println("result with hashmap "+StringCompressionNExpansion.compressionOfStringUsingHash("aabbbccccctttttt"));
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
}
