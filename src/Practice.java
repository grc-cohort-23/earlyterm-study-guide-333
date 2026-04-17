import java.util.ArrayList;
import java.util.List;
import java.util.HashSet;
import java.util.Set;

public class Practice {
    // Had to test with main because the JUnit tests don't run for some reason
    // I'll still make tests in the PracticeTest file
    public static void main(String[] args) {
        int[] numbers = {8, -2, 9, -5};

        int actual1 = 0;
        int maxDiff = maxDiff(numbers);

        System.out.println("I expected " + actual1 + ", and I got " + maxDiff);

        System.out.println();

        List<String> words = new ArrayList<>();
        words.add("jockey"); words.add("john"); words.add("matikanefukukitaru");
        words.add("jupiter"); words.add("jurisdiction"); words.add("man");

        String actual2 = "jurisdiction";
        String longestWord = longestWord(words, 'j');

        System.out.println("I expected " + actual2 + ", and I got " + longestWord);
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
}
