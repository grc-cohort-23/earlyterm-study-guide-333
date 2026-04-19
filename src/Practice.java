import java.util.*;

public class Practice {
    /**
     * Returns the difference between the largest and smallest integer in an array.
     * 
     * @param nums a non-empty, non-null array of numbers
     * @return the difference between the largest and smallest number
     */
    public static int maxDiff(int[] nums) { //O(n)
        int largest = 0;
        int smallest = nums[0];
        for(int num : nums){
            if(largest < num){
                largest = num;
            }
            if(smallest<num){
                smallest = num;
            }
        }
        return largest - smallest;
    }

//     Find the longest word that starts with a specific character letter in:
        public static String longWordStartingWith(List<String> theArray, char c){

        }
        // An ArrayList

        // Count how many words are longer than n characters and shorter than m characters in:

        // An array
        // An ArrayList
        // A HashSet
        // The values of a HashMap
        // The keys of a HashMap

        // Find the difference between the how many odd and even numbers there are in:

        // An array
        // An ArrayList
        // A HashSet
        // The values of a HashMap
        // The keys of a HashMap

        // Find the second-largest number in:

        // An array
        // An ArrayList
        // A HashSet
        // The values of a HashMap
        // The keys of a HashMap



    // TODO: Implement the other methods from the README AND tests for each one

    // For each method you are only required to implement it for one of the data
    // structures. But use a different data structure for each method. For example,
    // do maxDiff with an array, the next question with a Set, etc.
}
