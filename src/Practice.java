import java.util.*;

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
    public static int oddEvenCount(int[] nums){
        Map<String, Integer> count= new HashMap<>();
        count.put("odd", 0);
        count.put("even", 0);

        for(int num:nums){
            if(num%2==0){
                count.put("even", count.get("even")+1);
            }
            else{
                count.put("odd", count.get("odd")+1);
            }
        }
        if(count.get("odd")>count.get("even")){
            return count.get("odd")-count.get("even");
        }
        else{
            return count.get("even")-count.get("odd");
        }
    }

    public static int secondLargestNum(List<Integer> arr){
        int largest=arr.get(0);
        int secLargest=arr.get(0);
        for (int num:arr){
            if(num>largest){
                if(largest>secLargest){
                    secLargest=largest;
                }
                largest=num;
            }
            else if(num>secLargest){
                secLargest=num;
            }
        }
        return secLargest;
    }
    // For each method you are only required to implement it for one of the data
    // structures. But use a different data structure for each method. For example,
    // do maxDiff with an array, the next question with a Set, etc.
}
