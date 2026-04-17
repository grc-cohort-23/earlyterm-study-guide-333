import static org.junit.Assert.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

public class PracticeTest {

    // TODO: Make more tests for maxDiff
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
    void testMaxDiffForAnEmptyArray() {
        int[] numbers = {};

        int actual = Practice.maxDiff(numbers);

        assertEquals(0, actual);
    }

    @Test
    void testMaxDiffWithAscendingOrderArray() {
        int[] numbers = {1, 2, 3, 4, 5};

        int actual = Practice.maxDiff(numbers);

        assertEquals(4, actual);
    }

    @Test
    void testMaxDiffAllNumbersTheSameInTheArray() {
        int[] numbers = {6, 6, 6};

        int actual = Practice.maxDiff(numbers);

        assertEquals(0, actual);
    }
    
    // TODO: Make tests for each problem you solve

    // Tests for longestWord
    @Test
    void testLongestWordIfItWorksProperly() {
        List<String> words = new ArrayList<>();
        words.add("hello"); words.add("World"); words.add("handshake");

        String actual = Practice.longestWord(words, 'h');

        assertEquals("handshake", actual);
    }

    @Test
    void testLongestWordForEmptyArrayList() {
        List<String> words = new ArrayList<>();

        String actual = Practice.longestWord(words, 'h');

        assertEquals("", actual);
    }

    @Test
    void testLongestWordIfStringsInArrayListDoNotStartWithCharacter() {
        List<String> words = new ArrayList<>();
        words.add("man"); words.add("World"); words.add("shake");

        String actual = Practice.longestWord(words, 'h');

        assertEquals("", actual);
    }

    @Test
    void testLongestWordIfLargestWordDoesNotStartWithCharacter() {
        List<String> words = new ArrayList<>();
        words.add("jockey"); words.add("john"); words.add("matikanefukukitaru");
        words.add("jupiter"); words.add("jurisdiction"); words.add("man");

        String actual = Practice.longestWord(words, 'j');

        assertEquals("jurisdiction", actual);
    }
    
}


