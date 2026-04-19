import java.util.*;

public class Practice {
    /**
     * Returns the difference between the largest and smallest integer in an array.
     * 
     * @param nums a non-empty, non-null array of numbers
     * @return the difference between the largest and smallest number
     */
    public static int maxDiff(int[] nums) { //O(n) where n is the length of the array
        int largest = 0;
        int smallest = nums[0];
        for(int num : nums){
            if(largest < num){
                largest = num;
            }
            else if(smallest>num){
                smallest = num;
            }
        }
        return largest - smallest;
    }

//     Find the longest word that starts with a specific character letter in:
        public static String longWordStartingWith(HashSet<String> theArray, char c){ //O(n) where n is the length of the array
            String r = "";
            String start = c+"";

            for(String x : theArray){
                if(x.toLowerCase().startsWith(start) && x.length()>r.length()){
                    r = x;
                }
            }
            return r;
        }

        // Count how many words are longer than n characters and shorter than m characters in:
        public static int SpecificWordLength(Map<Integer, String> theMap, int n, int m){//O(n) where n is the size of the keyset of the map
            int r = 0;
            for(Integer x : theMap.keySet()){
                String y = theMap.get(x);
                if(y.length() > n && y.length() < m){
                    r++;
                }
            }
            return r;
        }

        // Find the difference between the how many odd and even numbers there are in:
        
        public static int diffOddEven(Map<Integer, String> theMap){// O(n) where n is the size of the KeySet of the map
            int odd = 0;
            int even = 0;

            for(Integer x : theMap.keySet()){
                if(x % 2 == 0) even++;
                else odd++;
            }

            //UseLess
            if(odd == even){
                System.out.println("There are the same ammount of even and odds in the KeySet of the map");
                return 0;
            } else if(odd > even){
                System.out.println("There are " + (odd - even) + " odd numbers in the KeySet of the map");
                return odd - even;
            } else{
                System.out.println("There are " + (even - odd) + " even numbers in the KeySet of the map");
                return even - odd;
            }
        }

        // Find the second-largest number in:
        public static int secondLargest(ArrayList<Integer> theArray){//O(n log n) where n is the length of the Array
            if(theArray.size() < 2) return 0;
            Collections.sort(theArray);//O(n log n)

            return theArray.get(theArray.size()-2);
        }

}
