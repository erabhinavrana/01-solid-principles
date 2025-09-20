package com.learn2code.singleresponsibility;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Exercise {
    public static final int THRESHOLD = 5;

    public static void main(String[] args) {

        System.out.println("Welcome to the Application!");

        // Get input from the user
        List<Integer> nums = getInputProcessor();

        // Process the input - sort the list
        sortProcessor(nums);

        // Display the result
        displayResult(nums);
    }

    /**
     * @return list of integers
     */
    private static List<Integer> getInputProcessor() {
        Scanner scanner = new Scanner(System.in);

        List<Integer> nums = new ArrayList<>();

        System.out.println("Enter 5 valid integers in the range [0, 10]");

        while (nums.size() < THRESHOLD) {

            String s = scanner.nextLine();

            Integer num = inputValidator(s);
            if (num == null) continue;

            nums.add(num);
        }
        scanner.close();
        return nums;
    }

    /**
     * @param s input string
     * @return integer or null if invalid
     */
    private static Integer inputValidator(String s) {
        try {
            Integer.parseInt(s);
        } catch (NumberFormatException nfe) {
            System.out.println("Invalid! Try again!");
            return null;
        }

        int num = Integer.parseInt(s);

        if (num < 0 || num > 10) {
            System.out.println("Invalid range! Try again!");
            return null;
        }
        return num;
    }

    /**
     * Sorts the list of integers in ascending order.
     *
     * @param nums
     */
    private static void sortProcessor(List<Integer> nums) {
        Collections.sort(nums);
    }

    /**
     * Displays the list of integers.
     *
     * @param nums
     */
    private static void displayResult(List<Integer> nums) {
        for (int num : nums)
            System.out.print(num + " ");
    }
}
