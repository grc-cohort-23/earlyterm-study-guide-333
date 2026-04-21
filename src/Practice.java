import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class Practice {
    /**
     * Returns the difference between the largest and smallest integer in an array.
     * 
     * @param nums a non-empty, non-null array of numbers
     * @return the difference between the largest and smallest number
     */
    public static int maxDiff(int[] nums) {
        // TODO: implement this
        int min = nums[0];
        int max = nums[0];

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


    // TODO: Implement the other methods from the README AND tests for each one

    // For each method you are only required to implement it for one of the data
    // structures. But use a different data structure for each method. For example,
    // do maxDiff with an array, the next question with a Set, etc.

    /**
     * Finds the longest word that starts with a specific letter.
     *
     * @param words ArrayList of words
     * @param letter starting character to match
     * @return longest matching word, or "" if none found
     */
    public static String longestWordStartingWith(ArrayList<String> words, char letter) {
        String longest = "";

        for (String word : words) {
            if (word != null && !word.isEmpty() && word.charAt(0) == letter) {
                if (word.length() > longest.length()) {
                    longest = word;
                }
            }
        }

        return longest;
    }


    /**
     * Counts how many words are longer than n characters and shorter than m characters.
     *
     * @param words HashSet of words
     * @param n lower bound (exclusive)
     * @param m upper bound (exclusive)
     * @return number of words with length n < length < m
     */
    public static int countWordsInRange(HashSet<String> words, int n, int m) {
        int count = 0;

        for (String word : words) {
            if (word != null && word.length() > n && word.length() < m) {
                count++;
            }
        }

        return count;
    }



    /**
     * Returns the difference between number of even and odd values in a HashMap.
     * (even count - odd count)
     *
     * @param map HashMap with Integer values
     * @return difference between even and odd counts
     */
    public static int evenOddDifference(HashMap<?, Integer> map) {
        int evenCount = 0;
        int oddCount = 0;

        for (Integer value : map.values()) {
            if (value != null) {
                if (value % 2 == 0) {
                    evenCount++;
                } else {
                    oddCount++;
                }
            }
        }

        return evenCount - oddCount;
    }



    /**
     * Finds the second-largest key in a HashMap.
     *
     * @param map HashMap with Integer keys
     * @return second-largest key, or Integer.MIN_VALUE if it doesn't exist
     */
    public static int secondLargestKey(HashMap<Integer, ?> map) {
        Set<Integer> keys = map.keySet();

        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int key : keys) {
            if (key > largest) {
                secondLargest = largest;
                largest = key;
            } else if (key > secondLargest && key != largest) {
                secondLargest = key;
            }
        }

        return secondLargest;
    }


}
