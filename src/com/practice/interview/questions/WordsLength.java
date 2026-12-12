package com.practice.interview.questions;

public class WordsLength {

    public static void main(String[] args) {
        String str = "Doing exercise is a therapy";
        String updatedStr = str.substring(0, str.lastIndexOf(" "));
        String nextUpdatedStr = updatedStr.substring(0, updatedStr.lastIndexOf(" "));
        findLengthOfLastWord(str);
        findLengthOfLastWord(updatedStr);
        findLengthOfLastWord(nextUpdatedStr);
        int n = 9;
        int[] arr = {9, 6, 4, 2, 3, 5, 7, 0, 1};
        System.out.println("missing Number is -->> " + findMissingNumber(arr, n));
        findPossibleSubStringsForString(str);
    }

    public static void findLengthOfLastWord(String demo) {
        String[] words = demo.split(" ");
        String lastWord = words[words.length - 1];
        System.out.println("length of last word -->> " + lastWord.length());
    }

    public static int findMissingNumber(int[] arr, int n) {
        int result = sumOfNaturalNumbers(n) - sumOfNumbers(arr);
        System.out.println("sum of array -->>> " + sumOfNumbers(arr));
        System.out.println("Sum of natural numbers -->>> " + sumOfNaturalNumbers(n));
        return result;

    }

    public static int sumOfNumbers(int[] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        return sum;
    }

    public static int sumOfNaturalNumbers(int n) {
        return (n * (n + 1)) / 2;
    }

    public static void findPossibleSubStringsForString(String str) {
        for (int i = 0; i < str.length(); i++) {
            for (int j = i + 1; j < str.length() + 1; j++) {
                System.out.println(str.substring(i, j));
            }
        }
    }
}
