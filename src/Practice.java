import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;


public class Practice {
    /**
     * Returns the difference between the largest and smallest integer in an ARRAY.
     * I added a main to run my functions
     */
    public static void main(String[] args) {

        int[] numbers = {8, -2, 9, -5};
        int result = maxDiff(numbers);
        System.out.println("Result of maxDiff: " + result);

        ArrayList<String> strings = new ArrayList<String>( Arrays.asList("Hello", "World", "Lorem", "Ipsum", "Hi"));
        int result2 = maxLength(strings, 'h');
        System.out.println("Result of maxLength: " + result2);

        HashSet<String> set = new HashSet<String>(Arrays.asList("Hello", "World", "Lorem", "Ipsum", "Hi", "reallybigword"));
        int result3 = greaterAndShorterThan(set, 10, 2);
        System.out.println("Result of maxLength: " + result3);

    }


    ////////////////////////////////////////////////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////
    /**
     * Returns the difference between the largest and smallest integer in an ARRAY.
     * 
     * @param nums a non-empty, non-null array of numbers
     * @return the difference between the largest and smallest number
     */
    public static int maxDiff(int[] nums) {
        int curMax = -1;
        for(int i = 0; i < nums.length; i++){
            for(int j = 0; j < nums.length; j++){
                curMax = Math.max(curMax, Math.abs(nums[i]-nums[j]));
            }
        }
        return curMax;
    }
    ////////////////////////////////////////////////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////
    /**
     * Returns the difference between the largest and smallest integer in an ARRAYLIST.
     * 
     * @param words a non-empty, non-null ArrayList of Strings
     * @param c the character to search for the longest starting word
     * @return the Longest word that sdtarts with given character
     */
    public static int maxLength(ArrayList<String> words, Character c) {
        int curMax = 0;
        for(String w : words){
            if(w.charAt(0) == c) {
                curMax = Math.max(curMax, w.length());
            }
        }
        return curMax;
    }
    ////////////////////////////////////////////////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////
    /**
     * Returns how many words are longer than n characters and shorter than m characters in: HASHSET
     * 
     * @param words a non-empty, non-null HashSet of Strings
     * @param max value for max character count of word being searched
     * @param min value for min characcter count of word being searched
     * @return the amount of words that are greater than min and shorter than max
     */
    public static int greaterAndShorterThan(HashSet<String> words, int max, int min) {
        int count = 0;
        if(max<min){return 0;} // makes sure code doesnt crash do to impossible values
        for(String w : words){
            if(w.length() > min && w.length() < max ) {
                count++;
            }
        }
        return count;
    }
}




    // TODO: Implement the other methods from the README AND tests for each one
    // For each method you are only required to implement it for one of the data
    // structures. But use a different data structure for each method. For example,
    // do maxDiff with an array, the next question with a Set, etc.