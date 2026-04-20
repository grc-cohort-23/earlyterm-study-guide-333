import static org.junit.Assert.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

import org.junit.jupiter.api.Test;

public class PracticeTest {

    //  Make more tests for maxDiff
    @Test
    void testMaxDiffPositiveAndNegative() {
        // Arrange
        int[] numbers = {8, -2, 9, -5};

        // Act
        int actual = Practice.maxDiff(numbers);

        // Assert
        // Largest: 9, Smallest: -5, Difference: 9 - -5 = 14
        assertEquals(14, actual);
    }
    @Test 
    void testMaxDiffAllSame() {
        // Arrange
        int[] numbers = {5, 5, 5, 5};

        // Act
        int actual = Practice.maxDiff(numbers);

        // Assert
        // Largest: 5, Smallest: 5, Difference: 5 - 5 = 0
        assertEquals(0, actual);
    }
    

    //  Count how many words are longer than n characters and shorter than m characters in
    @Test
    void testLongestWordFound() {
        // Arrange
        ArrayList<String> words = new ArrayList<>(List.of("LakeWashington", "Lake", "Kate", "Leander"));
        // Act
        String actual = Practice.longestWordString(words, 'L');
        // Assert
        assertEquals("LakeWashington", actual);
    }
    //  Count how many words are longer than n characters and shorter than m characters in a HashSet
    @Test
    void testCountWordsBetweenLengths() {
        // Arrange
        HashSet<String> words = new HashSet<>(List.of("LakeWashington", "Lake", "Kate", "Leander", "Meo"));
        int n = 3;
        int m = 10;

        // Act
        int actual = Practice.countWordsBetweenLengths(words, n, m);

        // Assert
        assertEquals(3, actual);
    }
    //  Find the difference between how many odd and even numbers are in the keys of a HashMap
    @Test
    void testOddEvenDiff() {
        // Arrange
        HashMap<Integer, String> map = new HashMap<>();
        map.put(1, "One");
        map.put(2, "Two");
        map.put(3, "Three");
        map.put(4, "Four");
        map.put(5, "Five"); 
        // Act
        int actual = Practice.oddEvenDiff(map);
        // Assert
        assertEquals(1, actual);
    }
    // Find the second-largest number in an ArrayList
    @Test
    void testSecondLargest() {
        // Arrange
        ArrayList<Integer> numbers = new ArrayList<>(List.of(3, 1, 4, 1, 5, 9));

        // Act
        int actual = Practice.secondLargest(numbers);

        // Assert
        assertEquals(5, actual);
    }
}


