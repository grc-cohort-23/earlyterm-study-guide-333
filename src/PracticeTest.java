import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

import org.junit.jupiter.api.Test;

public class PracticeTest {

    // TODO: Make more tests for maxDiff
    @Test
    void testMaxDiffPositiveAndNegative() {
        // Arrange
        int[] numbers = {8, -2, 9, 100};
        // Act
        int actual = Practice.maxDiff(numbers);
        // Assert
        // Largest: 9, Smallest: -5, Difference: 9 - -5 = 14
        assertEquals(14, actual);
    }


    @Test
    void testMaxLengthBasicCase() {
        // Arrange
        ArrayList<String> words = new ArrayList<>();
        words.add("apple");
        words.add("ape");
        words.add("banana");
        words.add("apricot");
        // Act
        int result = Practice.maxLength(words, 'a');
        // Assert
        // "apricot" is longest starting with 'a'
        assertEquals(7, result); 
    }

    @Test
    void testgreaterAndShorterThan() {
        // Arrange
        HashSet<String> set = new HashSet<String>(Arrays.asList("Hello", "World", "Lorem", "Ipsum", "Hi", "reallybigword"));
        // Act
        int result3 = Practice.greaterAndShorterThan(set, 10, 2)
        // Assert
        // should return 4
        assertEquals(4, result3); 
    }

    @Test
    void testOddsVsEvensMapValues_basicCase() {
        // Arrange
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(1, 10); // even
        map.put(2, 3);  // odd
        map.put(3, 7);  // odd
        map.put(4, 4);  // even

        // Act
        int result = Practice.oddsVsEvensMapValues(map);

        // Assert
        // should return 0 
        assertEquals(0, result);
    }

    @Test
    void testsecondLargestValueOfMapKeys_basicCase() {
        // Arrange
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(1,1);
        map.put(3,4);
        map.put(15,9);
        map.put(12,11); //<---Second largest key here
        map.put(5,5);

        // Act
        int result = Practice.secondLargestValueOfMapKeys(map);

        // Assert
        // should return 12
        assertEquals(12, result);
    }
    

    // TODO: Make tests for each problem you solve
}


