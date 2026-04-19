import static org.junit.Assert.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

import org.junit.jupiter.api.Test;

//had to use: 
//  mkdir -p out && javac -cp lib/junit-platform-console-standalone-1.12.0.jar src/*.java -d out && java -jar lib/junit-platform-console-standalone-1.12.0.jar --class-path out --scan-class-path

//to make it work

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
    

    // TODO: Make tests for each problem you solve

//     Find the longest word that starts with a specific character letter in:
        //public static String longWordStartingWith(HashSet<String> theArray, char c)
        @Test
        void testLongestWordStartingWithASpecificCheracter(){
            //Arange
            HashSet<String> theSet = new HashSet<>();
            theSet.add("Aluminium");
            theSet.add("arbuz");
            theSet.add("gopnic");
            char c = 'a';
            //Act
            String actual = Practice.longWordStartingWith(theSet, c);

            //Assert
            assertEquals("Aluminium", actual);
        }

        // // Count how many words are longer than n characters and shorter than m characters in:
        // public static int SpecificWordLength(Map<Integer, String> theMap, int n, int m)
        @Test
        void testHowManyWordsAreLongerAndShorter(){
            //Arange
            Map<Integer, String> theMap = new HashMap<>();
            theMap.put(0, "Arbuz");
            theMap.put(1, "H");
            theMap.put(2, "Hello");
            theMap.put(3, "Hello, how are you?");
            theMap.put(4, "Select");
            int n =2;
            int m =8;
            //Act
            int actual = Practice.SpecificWordLength(theMap, n, m);

            //Assert
            assertEquals(3, actual);
        }

        // Find the difference between the how many odd and even numbers there are in:
        // public static int diffOddEven(Map<Integer, String> theMap)
        @Test
        void testTheDiffrerenceBetweenOddsAndEvens(){
            //Arange
            Map<Integer, String> theMap = new HashMap<>();
            theMap.put(0, "Arbuz");
            theMap.put(1, "H");
            theMap.put(2, "Hello");
            theMap.put(3, "Hello, how are you?");
            theMap.put(4, "Select");
            //Act
            int actual = Practice.diffOddEven(theMap);

            //Assert
            assertEquals(1, actual);
        }

        // // Find the second-largest number in:
        // public static int secondLargest(ArrayList<Integer> theArray)
        @Test
        void testSecondLargest(){
            //Arange
            ArrayList<Integer> theList = new ArrayList<>();
            theList.add(100);
            theList.add(1);
            theList.add(5);
            theList.add(10);
            theList.add(15);
            theList.add(20);
            //Act
            int actual = Practice.secondLargest(theList);

            //Assert
            assertEquals(20, actual);
        }
}


