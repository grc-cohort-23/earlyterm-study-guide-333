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
        int largest=0;
        int smallest=nums[0];
        for (int n:nums){
            if(n>largest){
                largest=n;
            }
            if(n<smallest){
                smallest=n;
            }
        }
        return largest-smallest;
    }
    public static String specificCharString(String sentence, char character){
        String[] words = sentence.split(" ");
        String longest="";
        for (String word:words){
            if(word.charAt(0)==character && word.length()>longest.length()){
                longest=word;
            }
        }
        return longest;
    }
    public static int wordCount(Set<String> words, int n, int m){
        int count=0;
        for (String word:words){
            if(word.length()>n||word.length()<m){
                count++;
            }
        }
        return count;
    }
    // For each method you are only required to implement it for one of the data
    // structures. But use a different data structure for each method. For example,
    // do maxDiff with an array, the next question with a Set, etc.
}
