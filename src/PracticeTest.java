import static org.junit.Assert.*;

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
    
}


