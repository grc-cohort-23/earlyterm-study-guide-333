
//import static org.junit.Assert.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class PracticeTest {

    // TODO: Make more tests for maxDiff
    @Test
    public void testMaxDiffPositiveAndNegative() {
        // Arrange
        int[] numbers = {8, -2, 9, -5};
        // Act
        int actual = Practice.maxDiff(numbers);
        // Assert
        // Largest: 9, Smallest: -5, Difference: 9 - -5 = 14
        assertEquals(14, actual);
    }

    @Test
    void testMaxDiffNormalCase() {
        // Arrange
        int[] nums = {3, 10, 6, 2, 8};
        // Act
        int result = Practice.maxDiff(nums);
        // Assert
        assertEquals(8, result);
    }

    @Test
    void testMaxDiffSingleElement() {
        // Arrange
        int[] nums = {5};
        // Act
        int result = Practice.maxDiff(nums);
        // Assert
        assertEquals(0, result); 
    }
    

    // longestWordStartingWith(ArrayList<String> words, char letter)
    @Test
    void testLongestWordNormalCase() {
        // Arrange
        ArrayList<String> words = new ArrayList<>();
        words.add("apple");
        words.add("ant");
        words.add("anchor");
        words.add("banana");
        // Act
        String result = Practice.longestWordStartingWith(words, 'a');
        // Assert
        assertEquals("anchor", result);
    }

    @Test
    void testNoMatchingWords() {
        // Arrange
        ArrayList<String> words = new ArrayList<>();
        words.add("banana");
        words.add("cat");
        words.add("dog");
        // Act
        String result = Practice.longestWordStartingWith(words, 'z');
        // Assert
        assertEquals("", result);
    }


    // countWordsInRange(HashSet<String> words, int n, int m)
    @Test
    void testCountWordsNormalCase() {
        // Arrange
        HashSet<String> words = new HashSet<>();
        words.add("cat");       // 3
        words.add("elephant");  // 8
        words.add("tiger");     // 5
        words.add("dog");       // 3
        words.add("lion");      // 4
        // Act
        int result = Practice.countWordsInRange(words, 3, 8);
        // Assert
        // valid lengths: lion(4), tiger(5) => 2
        assertEquals(2, result);
    }

    @Test
    void testCountWordsNoMatches() {
        // Arrange
        HashSet<String> words = new HashSet<>();
        words.add("a");
        words.add("bb");
        words.add("ccccccc");
        // Act
        int result = Practice.countWordsInRange(words, 5, 10);
        // Assert
        // no word has length > 5 and < 10
        assertEquals(1, result);
    }


    // evenOddDifference(HashMap<?, Integer> map)
    @Test
    void testEvenOddDifferenceBalancedCase() {
        // Arrange
        HashMap<String, Integer> map = new HashMap<>();
        map.put("A", 2); // even
        map.put("B", 3); // odd
        map.put("C", 4); // even
        map.put("D", 5); // odd
        // Act
        int result = Practice.evenOddDifference(map);
        // Assert
        // even = 2, odd = 2 → 2 - 2 = 0
        assertEquals(0, result);
    }

    @Test
    void testEvenOddDifferenceMoreEvens() {
        // Arrange
        HashMap<String, Integer> map = new HashMap<>();
        map.put("X", 10); // even
        map.put("Y", 6);  // even
        map.put("Z", 3);  // odd
        // Act
        int result = Practice.evenOddDifference(map);
        // Assert
        // even = 2, odd = 1 → 2 - 1 = 1
        assertEquals(1, result);
    }


    // secondLargestKey(HashMap<Integer, ?> map)
    @Test
    void testSecondLargestNormalCase() {
        // Arrange
        HashMap<Integer, String> map = new HashMap<>();
        map.put(10, "A");
        map.put(5, "B");
        map.put(20, "C");
        map.put(15, "D");
        // Act
        int result = Practice.secondLargestKey(map);
        // Assert
        // keys: 20, 15, 10, 5 → second largest = 15
        assertEquals(15, result);
    }

    @Test
    void testSecondLargestWithNegativeNumbers() {
        // Arrange
        HashMap<Integer, String> map = new HashMap<>();
        map.put(-10, "A");
        map.put(-5, "B");
        map.put(-20, "C");
        map.put(-15, "D");
        // Act
        int result = Practice.secondLargestKey(map);
        // Assert
        // keys: -5, -10, -15, -20 → second largest = -10
        assertEquals(-10, result);
    }
    
}


