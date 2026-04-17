import java.util.ArrayList;
import java.util.List;
import java.util.HashSet;
import java.util.Set;

public class Practice {
    // Had to test with main because the JUnit tests don't run for some reason
    // I'll still make tests in the PracticeTest file
    public static void main(String[] args) {
        // maxDiff
        int[] numbers = {8, -2, 9, -5};

        int actual1 = 14;
        int maxDiff = maxDiff(numbers);

        System.out.println("I expected " + actual1 + ", and I got " + maxDiff);

        System.out.println();

        // longestWord
        List<String> words1 = new ArrayList<>();
        words1.add("jockey"); words1.add("john"); words1.add("matikanefukukitaru");
        words1.add("jupiter"); words1.add("jurisdiction"); words1.add("man");

        String actual2 = "jurisdiction";
        String longestWord = longestWord(words1, 'j');

        System.out.println("I expected " + actual2 + ", and I got " + longestWord);

        System.out.println();

        // wordCount
        Set<String> words2 = new HashSet<>();
        words2.add("hamburger"); words2.add("pizza"); words2.add("tom"); words2.add("pi");
        words2.add("     ");

        int actual3 = 3;
        int wordCount = wordCount(words2, 4, 3);

        System.out.println("I expected " + actual3 + ", and I got " + wordCount);
    }

    /**
     * Returns the difference between the largest and smallest integer in an array.
     * 
     * @param nums a non-empty, non-null array of numbers
     * @return the difference between the largest and smallest number
     */
    public static int maxDiff(int[] nums) {
        // TODO: implement this
        if (nums.length == 0) {
            return 0;
        }

        int largest = nums[0];
        int smallest = nums[0];

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > largest) {
                largest = nums[i];
            }
            if (nums[i] < smallest) {
                smallest = nums[i];
            }
        }

        return largest - smallest;
    }


    // TODO: Implement the other methods from the README AND tests for each one

    // For each method you are only required to implement it for one of the data
    // structures. But use a different data structure for each method. For example,
    // do maxDiff with an array, the next question with a Set, etc.

    /** 
     * Returns the longest word that starts with a specific character in an ArrayList.
     * @param list An ArrayList of Strings
     * @param letter The character that the returned String will start with
     * @return The longest word beginning with the character that's passed down
     */
    public static String longestWord(List<String> list, Character letter) {
        if (list.size() == 0) {
            return "";
        }

        String longest = "";
        Set<String> words = new HashSet<>();

        for (String str : list) {
            str = str.toLowerCase();
            if (str.startsWith(Character.toString(letter))) {
                words.add(str);
            }
        }

        for (String word : words) {
            if (word.length() > longest.length()) {
                longest = word;
            }
        }

        return longest;
    }

    /** 
     * Returns a count of how many words are longer than n characters and shorter than m characters.
     * @param set A HashSet of Strings
     * @param n The amount of characters that the word length is longer than
     * @param m The amount of characters that the word is shorter than
     * @return The amount of words that pass the criteria
     */
    public static int wordCount(Set<String> set, int n, int m) {
        if (set.size() == 0) {
            return 0;
        }

        int count = 0;

        for (String str : set) {
            if (str.trim() != "") {
                if (str.length() > n) {
                    count++;
                }
                if (str.length() < m) {
                    count++;
                }
            }
        }

        return count;
    }
}
