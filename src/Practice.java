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
        public static String longWordStartingWith(HashSet<String> theArray, char c){ //O(n)
            String r = "";
            String start = c+"";

            for(String x : theArray){
                if(x.startsWith(start) && x.length()>r.length()){
                    r = x;
                }
            }

            return r;
        }
        // An HashSet

        // Count how many words are longer than n characters and shorter than m characters in:

        // A ArrayList
        // The values of a HashMap
        // The keys of a HashMap

        // Find the difference between the how many odd and even numbers there are in:

        // A HashSet
        // The values of a HashMap
        // The keys of a HashMap

        // Find the second-largest number in:
        public static int secondLargest(ArrayList<Integer> theArray){//O(n log n)
            Collections.sort(theArray);//O(n log n)

            return theArray.get(1);
        }

}
