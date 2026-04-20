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
    

    // For each method you are only required to implement it for one of the data
    // structures. But use a different data structure for each method. For example,
    // do maxDiff with an array, the next question with a Set, etc.
}
