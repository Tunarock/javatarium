package streams;

import java.util.Arrays;
import java.util.List;

public class StreamsPlayground {



    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1,2,3,4,5,6,7,8,9,10);







    }


    // https://medium.com/javarevisited/you-dont-know-java-streams-in-practice-do-you-826e6aebba81


    /**
     * Find the sum of all even numbers in a list of integers.
     */
    private int sumAllEvenNumber(List<Integer> numbers){
        return numbers.stream()
                .filter(num -> num % 2 == 0)
                .mapToInt(Integer::intValue)
                .sum();
    }

    /**
     * Find and print the count of strings that have length greater than 5.
     */

    /**
     * Implement a function that takes a list of integers as input
     * and returns a new list containing the square of each element.
     */

    /**
     * Find the maximum element in a list of integers.
     */


    /**
     * Concatenate all the strings in a list into a single string.
     */


    /**
     * Convert each string to uppercase and then sort them in alphabetical order.
     */


    /**
     * Find the average of all the numbers in a list of doubles using Streams.
     */


    /**
     *  Create a new list that contains only unique words (remove duplicates).
     */


    /**
     * Check if all elements in a List satisfy a given condition using streams.
     */


    /**
     * Check if a list contains a specific element using streams.
     */


    /**
     * Find the longest string in a list using streams.
     * /


    /**
     * Remove null values from a list using streams.
     */


    /**
     *  Problem Statement: GROUP BY Department and Find Max Salary
     */



    /**
     * Find Second Smallest Element in a List
     */


    /**
     *  Find Intersection of Two Lists
     */

}
