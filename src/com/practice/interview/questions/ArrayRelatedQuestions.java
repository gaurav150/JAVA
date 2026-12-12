package com.practice.interview.questions;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class ArrayRelatedQuestions {
    public static void main(String[] args) {
        int[] nums = {3,2,3};
        int[] arr = new int[] {2,3,4,4,5,6,6};
        findMajorityElementOfArray(nums);
        removeDuplicateAndSizeOfArray(arr);
    }



    public static void findMajorityElementOfArray(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (Integer num: nums) {
            if(map.containsKey(num)) {
                map.put(num, map.get(num)+1);
            } else {
                map.put(num,1);
            }
        }
        Set<Integer> set =  map.keySet();
        int max = 0;
        int maxNum = 0;
        for(Integer num: set){
            if(map.get(num) > max) {
                max = map.get(num);
                maxNum = num;
            }
        }
        System.out.println("Majority element is : "+ maxNum + " frequency is -> "+ max);
    }

    public static void removeDuplicateAndSizeOfArray(int[] arr){
        Set<Integer> set =  new HashSet<>();
        for(int i = 0; i < arr.length; i++) {
            set.add(arr[i]);
        }
        System.out.println(set);
        System.out.println(" "+ "Size of set is "+ set.size());
    }
}
