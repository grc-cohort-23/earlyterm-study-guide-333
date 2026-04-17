import static org.junit.Assert.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.Map;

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
    void testMaxDiffForLargestAndSmallestBeingTheSame() {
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
    void testWordCountIfThereIsAStringThatContainsOnlySpaces() {
        Set<String> words = new HashSet<>();
        words.add("hamburger"); words.add("pizza"); 
        words.add("tom"); words.add("pi"); words.add("     ");

        int actual = Practice.wordCount(words, 4, 3);

        assertEquals(3, actual);
    }

    // Tests for oddEvenDifference
    @Test
    void testOddEvenDifferenceIfItWorksProperly() {
        Map<String, Integer> map = new HashMap<>();
        map.put("John", 19); map.put("Sanders", 18); map.put("Sam", 11);

        int actual = Practice.oddEvenDifference(map);

        assertEquals(1, actual);
    }

    @Test
    void testOddEvenDifferenceForEmptyValuesOfAHashMap() {
        Map<String, Integer> map = new HashMap<>();

        int actual = Practice.oddEvenDifference(map);

        assertEquals(0, actual);
    }

    @Test 
    void testOddEvenDifferenceForNegativeDifference() {
        Map<String, Integer> map = new HashMap<>();
        map.put("John", 19); map.put("Sanders", 18); map.put("Sam", 11);
        map.put("Sofia", 16); map.put("Nate", 16); map.put("Soma", 54);

        int actual = Practice.oddEvenDifference(map);

        assertEquals(-2, actual);
    }

    @Test
    void testOddEvenDifferenceForNegativeIntegersRead() {
        Map<String, Integer> map = new HashMap<>();
        map.put("John", -2); map.put("Sanders", -65); map.put("Sam", -67);

        int actual = Practice.oddEvenDifference(map);

        assertEquals(1, actual);
    }

    // Tests for secondLargestNumber
    @Test
    void testSecondLargestNumberForASimpleSetOfNumbers() {
        Map<Integer, String> map = new HashMap<>();
        map.put(1, "Saruky"); map.put(2, "Jamie Paige"); map.put(3, "Saster");

        int actual = Practice.secondLargestNumber(map.keySet());

        assertEquals(2, actual);
    }

    @Test
    void testSecondLargestNumberForAnEmptyKeySet() {
        Map<Integer, String> map = new HashMap<>();

        int actual = Practice.secondLargestNumber(map.keySet());

        assertEquals(0, actual);
    }

    @Test
    void testSecondLargestForAKeySetWithOnlyNegatives() {
        Map<Integer, String> map = new HashMap<>();
        map.put(-1, "Saruky"); map.put(-5, "Jamie Paige");
        map.put(-10, "Saster"); map.put(-4, "Alterclad");

        int actual = Practice.secondLargestNumber(map.keySet());

        assertEquals(-4, actual);
    }

    @Test
    void testSecondLargestForAKeySetWithOnlyTwoNumbers() {
        Map<Integer, String> map = new HashMap<>();
        map.put(20, "Saruky"); map.put(10, "Jamie Paige");

        int actual = Practice.secondLargestNumber(map.keySet());

        assertEquals(10, actual);
    }

    @Test
    void testSecondLargestForABigUnorderedKeySet() {
        Map<Integer, String> map = new HashMap<>();
        map.put(65, "Saruky"); map.put(12, "Jamie Paige");
        map.put(59, "Saster"); map.put(76, "Alterclad");
        map.put(99, "Flavor Foley");

        int actual = Practice.secondLargestNumber(map.keySet());

        assertEquals(76, actual);
    }
}


