import static org.junit.Assert.*;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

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
    void testMaxDiffPositiveAndPositive(){
        int[] numbers= {10,20,30,40};
        int actual = Practice.maxDiff(numbers);

        assertEquals(actual, 30);
    }
    

    @Test
    void testspecificCharString(){
        String sentance = "ActionScript is the best coding language of all time ";
        String actual = Practice.specificCharString(sentance, 'A');

        assertEquals(actual, "ActionScript");

    }

    @Test
    void testWordCount(){
        Set<String> words = new HashSet<>();
        words.add("to");
        words.add("Apple");
        words.add("Java");
        words.add("of");
        words.add("Javascript");
        int actual= Practice.wordCount(words, 4,3);
        assertEquals(actual,4);
    }

    @Test
    void testOddEvenCount(){
        int[] nums={2,3,4,1,4,8};
        int actual = Practice.oddEvenCount(nums);
        assertEquals(actual,2);
    }

    @Test
    void testSecondLargestNum(){
        List<Integer> nums= new ArrayList<>(List.of(1,2,4,6,3,8,7,1));
        int actual = Practice.secondLargestNum(nums);
        assertEquals(actual,7);
    }
}


