import static org.junit.Assert.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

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

    // Tests for wordCount
    @Test
    void testWordCountIfItWorksProperly() {
        Set<String> words = new HashSet<>();
        words.add("hello"); words.add("world"); words.add("hey"); words.add("hi");

        int actual = Practice.wordCount(words, 4, 3);

        assertEquals(3, actual);
    }

    @Test
    void testWordCountForEmptySet() {
        Set<String> words = new HashSet<>();

        int actual = Practice.wordCount(words, 4, 3);

        assertEquals(0, actual);
    }

    @Test
    void testWordCountForSameParameterValues() {
        Set<String> words = new HashSet<>();
        words.add("hello"); words.add("world"); words.add("hey"); words.add("hi"); words.add("same");

        int actual = Practice.wordCount(words, 4, 4);

        assertEquals(4, actual);
    }

    @Test
    void testWordCountIfThereIsAStringContainsOnlySpaces() {
        Set<String> words = new HashSet<>();
        words.add("hamburger"); words.add("pizza"); 
        words.add("tom"); words.add("pi"); words.add("     ");

        int actual = Practice.wordCount(words, 4, 3);

        assertEquals(3, actual);
    }
}


