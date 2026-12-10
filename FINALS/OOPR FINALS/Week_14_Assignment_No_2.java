package com.mycompany.week_14_assignment_no_2;

import java.util.Scanner;

public class Week_14_Assignment_No_2 {

    static Scanner sc = new Scanner(System.in);

    // Reads one whole number; asks again if the input is not an integer
    static int readInt() {
        while (!sc.hasNextInt()) {
            System.out.print("Invalid input. Enter a whole number: ");
            sc.next();
        }
        return sc.nextInt();
    }

    // Reads a whole number that must be at least min
    static int readInt(String prompt, int min) {
        System.out.print(prompt);
        int value = readInt();
        while (value < min) {
            System.out.print("Value must be at least " + min + ". Try again: ");
            value = readInt();
        }
        return value;
    }

    public static void main(String[] args) {
        // The user decides how many numbers to enter
        int total = readInt("How many numbers do you want to enter? ", 1);
        int cols = readInt("How many numbers per row? ", 1);
        int rows = (total + cols - 1) / cols;      // enough rows to hold all numbers

        int[][] numbers = new int[rows][cols];

        // Input: the user types every number
        System.out.println("Enter " + total + " numbers:");
        int entered = 0;
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                if (entered < total) {
                    numbers[row][col] = readInt();
                    entered++;
                }
            }
        }

        // Input: the number to search
        System.out.print("Enter a number to search: ");
        int target = readInt();

        // Count how many times the number occurs (only the cells that were filled)
        int count = 0;
        int checked = 0;
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                if (checked < total) {
                    if (numbers[row][col] == target) {
                        count++;
                    }
                    checked++;
                }
            }
        }

        if (count == 0) {
            System.out.println("Number " + target + " is not found in the list.");
        } else {
            System.out.println("Occurrence/s: " + count);
        }
    }
}

