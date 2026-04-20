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
    void testMaxDiffAllSame() {
        // Arrange
        int[] numbers = {5, 5, 5, 5};

        // Act
        int actual = Practice.maxDiff(numbers);

        // Assert
        // Largest: 5, Smallest: 5, Difference: 5 - 5 = 0
        assertEquals(0, actual);
    }
    

    // TODO: Count how many words are longer than n characters and shorter than m characters in
    @Test
    void testLongestWordFound() {
        // Arrange
        ArrayList<String> words = new ArrayList<>(List.of("Meomeo", "GauGau", "Kate", "Leander"));
        // Act
        String actual = Practice.longestWordString(words, 'L');
        // Assert
        assertEquals("Leander", actual);
    }
}


