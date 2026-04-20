import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class Practice {
    /**
     * Returns the difference between the largest and smallest integer in an array.
     * 
     * @param nums a non-empty, non-null array of numbers
     * @return the difference between the largest and smallest number
     */
    public static int maxDiff(int[] nums) {
        int min = nums[0];
        int max = nums[0];
        // Loop through the array to find the min and max values
        for (int num : nums) {
            if (num < min) {
                min = num;
            }
            if (num > max) {
                max = num;
            }
        }
        return max - min;
    }

    // Find the longest word that starts with a specific character letter in:
    public static String longestWordString(ArrayList<String> words, char c) {
        // Loop through the list of words and find the longest word that starts with the character c
        String longest = "";
        for (String word : words) {
            if (!word.isEmpty() && word.charAt(0) == c) {
                if (word.length() > longest.length()) {
                    longest = word;
                }
            }
        }
        return longest;
    }
    // Count the number of words in a HashSet that have a length between n and m 
    public static int countWordsBetweenLengths(HashSet<String> words, int n, int m) {
        int count = 0;
        for (String word : words) {
            // Check if the length of the word is greater than n and less than m
            if (word.length() > n && word.length() < m) {
                count++;
            }
        }
        return count;
    }

    // Find the difference between how many odd and even numbers are in the keys of a HashMap
    public static int oddEvenDiff(HashMap<Integer, String> map) {
        int odd = 0;
        int even = 0;
        // Loop through the keys of the HashMap and count how many are odd n even
        for (int key : map.keySet()) {
            if (key % 2 == 0) {
                even++;
            } else {
                odd++;
            }
        }
        return odd - even;
    }
    // Find the second-largest number in the values of a HashMap
    public static int secondLargest(ArrayList<Integer> nums) {
        // Loop through the list of numbers and find the second-largest number
        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        for (int val : nums) {
            if (val > first) {
                second = first;
                first = val;
            } else if (val > second) {
                second = val;
            }
        }
        return second;
    }
}
