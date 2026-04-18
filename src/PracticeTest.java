import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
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
    

    // TODO: Make tests for each problem you solve
}


