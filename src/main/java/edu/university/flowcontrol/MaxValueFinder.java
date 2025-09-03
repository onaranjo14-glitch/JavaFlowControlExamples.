package edu.university.flowcontrol;

import java.util.Scanner;

/**
 * This program finds the maximum value from a list of integers.
 * The user first inputs an integer N, representing how many numbers will follow.
 * Then N integers are entered, and the program returns the largest one.
 *
 * Author: YourName
 * Institution: Politécnico Grancolombiano
 */

public class MaxValueFinder {

    public static void main(String[] args) {

        // Scanner object to read user input from the console
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of values to compare (N): ");
        int numberOfValues = scanner.nextInt();

        // Initialize max with the lowest possible value
        int max = Integer.MIN_VALUE;

        // Loop N times to read and compare values
        for (int i = 1; i <= numberOfValues; i++) {
            System.out.print("Enter number " + i + ": ");
            int current = scanner.nextInt();

            // Update max if the current value is greater
            if (current > max) {
                max = current;
            }
        }

        // Display the result
        System.out.println("The largest number is: " + max);

        // Close the scanner to avoid resource leaks
        scanner.close();
    }
}
