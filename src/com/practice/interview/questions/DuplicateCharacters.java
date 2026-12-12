package com.practice.interview.questions;

import java.util.HashMap;
import java.util.Set;

public class DuplicateCharacters {


    public static void main(String[] args) {
        findDuplicatesCharacters("abcgtfdihbigjansougdygkphsdogfuoyg");
        findDuplicateWords("This is is a very very good good example.");
    }

    public static void findDuplicatesCharacters(String demo) {
        char[] ch = demo.toCharArray();
        HashMap<Character, Integer> map = new HashMap<>();
        for(Character c: ch) {
            if(map.containsKey(c)){
                map.put(c, map.get(c)+1);
            } else {
                map.put(c,1);
            }
        }
        Set<Character> set = map.keySet();

        for(Character character: set){
            if(map.get(character)> 1){
                System.out.println("Duplicate character is : "+ character +
                        "--->> "+ map.get(character));
            }
        }
    }

    public static void findDuplicateWords(String demo) {
        String[] words = demo.split(" ");
        HashMap<String, Integer> map = new HashMap<>();
        for(String word: words) {
            if(map.containsKey(word)){
                map.put(word,map.get(word)+1);
            } else {
                map.put(word,1);
            }
        }

        Set<String> set =  map.keySet();

        for(String s: set) {
            if(map.get(s) > 1) {
                System.out.println(" Duplicate Words are : "+ s+" -->> "+ map.get(s));
            }
        }
    }
}
